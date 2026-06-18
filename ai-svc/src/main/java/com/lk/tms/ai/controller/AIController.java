package com.lk.tms.ai.controller;

import com.lk.tms.ai.tool.CurrentDateTimeTools;
import com.lk.tms.ai.tool.DataQueryTool;
import com.lk.tms.common.ApiResponse;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.ToolCallAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.markdown.MarkdownDocumentReader;
import org.springframework.ai.reader.markdown.config.MarkdownDocumentReaderConfig;
import org.springframework.ai.tool.function.FunctionToolCallback;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import reactor.core.publisher.Flux;

import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/v1/ai")
public class AIController {
    private static final PromptTemplate DEFAULT_PROMPT_TEMPLATE = new PromptTemplate("""
            在你回答用户消息时，可以参考以下知识库数据：
            ---------------------
            {question_answer_context}
            ---------------------
            
            如果用户需要查询TMS业务数据，可以调用queryDatabase工具。调用工具时必须生成MySQL只读SELECT SQL，不能生成写入、删除、修改或DDL语句。查询业务表时默认过滤is_delete = 0。
            
            可查询的核心表结构：
            - base_user(id, username, tel, email, create_time, create_user, modify_time, modify_user, is_delete)，禁止查询password字段
            - base_driver(id, user_id, name, sex, tel, birthday, driving_license, identification_card, license_plate_number, create_time, create_user, modify_time, modify_user, is_delete)
            - base_role(id, role_name, create_time, create_user, modify_time, modify_user, is_delete)
            - rel_user_role(id, user_id, role_id, create_time, create_user, modify_time, modify_user, is_delete)
            - base_site(id, site_code, site_name, longitude, latitude, province, city, district, address, create_time, create_user, modify_time, modify_user, is_delete)
            - base_warehouse(id, warehouse_code, warehouse_name, province, city, district, address, create_time, create_user, modify_time, modify_user, is_delete)
            - base_material(id, erp_id, material_code, material_name, unit, unit_price, manufacturer, weight, create_time, create_user, modify_time, modify_user, is_delete)
            - tms_order(id, erp_id, order_code, customer, order_date, order_status, carrier_company, delivery_date, warehouse_code, delivery_province, delivery_city, delivery_district, delivery_address, delivery_tel, quantity, create_time, create_user, modify_time, modify_user, is_delete)
            - tms_order_item(id, erp_id, order_code, material_code, material_name, quantity, unit, unit_price, manufacturer, create_time, create_user, modify_time, modify_user, is_delete)
            - tms_return_order(id, return_order_code, original_order_id, original_order_code, return_source, return_reason_type, return_reason, return_status, delivery_province, delivery_city, delivery_district, delivery_address, quantity, create_time, create_user, modify_time, modify_user, is_delete)
            - tms_return_order_item(id, return_order_id, return_order_item_id, material_code, material_name, quantity, return_quantity, unit, unit_price, manufacturer, create_time, create_user, modify_time, modify_user, is_delete)
            - tms_logistics_record(id, order_id, operator_username, operator_name, role_id, role_name, operation_type, operation_type_name, longitude, latitude, province, city, district, address, create_time, create_user, modify_time, modify_user, is_delete)
            - rel_driver_assigned_order(id, driver_id, order_number, delivery_status, create_time, create_user, modify_time, modify_user, is_delete)
            - rel_site_staff(id, user_id, site_id, create_time, create_user, modify_time, modify_user, is_delete)
            """);


    private final ChatClient chatClient;
    private final VectorStore vectorStore;

    public AIController(ChatClient.Builder builder, ChatMemory chatMemory, VectorStore vectorStore) {
        this.vectorStore = vectorStore;
        this.chatClient = builder
                .defaultAdvisors(MessageChatMemoryAdvisor
                        .builder(chatMemory)
                        .order(ToolCallAdvisor.DEFAULT_ORDER - 1)
                        .build())
                .build();
    }

    @GetMapping(value = "/chat")
    public Flux<String> chat(@RequestParam("message") String message, @RequestParam("conversationId") String conversationId, HttpServletResponse response) {
        response.setCharacterEncoding(StandardCharsets.UTF_8);
        FunctionToolCallback<Void, LocalDateTime> currentDateTimeToolCallback = FunctionToolCallback
                .builder("currentDateTime", new CurrentDateTimeTools())
                .description("获取当前日期和时间")
                .build();
        FunctionToolCallback<DataQueryTool.Request, String> dataQueryTool = FunctionToolCallback.builder("queryDatabase", new DataQueryTool())
                .description("执行MySQL只读SELECT查询并返回JSON结果。参数为sql字段，值必须是一条SELECT SQL；禁止查询password字段，业务表默认加is_delete = 0")
                .inputType(DataQueryTool.Request.class)
                .build();
        List<Document> documents = vectorStore.similaritySearch(message);
        String document = documents.stream().map(Document::getText).collect(Collectors.joining(System.lineSeparator()));
        return chatClient
                .prompt(DEFAULT_PROMPT_TEMPLATE.render(Map.of("question_answer_context", document)))
                .user(message)
                .advisors(e -> e.param(ChatMemory.CONVERSATION_ID, conversationId))
                .tools(e -> e.callbacks(currentDateTimeToolCallback, dataQueryTool))
                .stream()
                .content();
    }

    @PostMapping("/knowledge")
    public ApiResponse<Void> uploadKnowledge(@RequestParam("file") MultipartFile file) {
        MarkdownDocumentReaderConfig config = MarkdownDocumentReaderConfig.builder()
                .withAdditionalMetadata("file_name", Objects.requireNonNull(file.getOriginalFilename()))
                .build();
        MarkdownDocumentReader reader = new MarkdownDocumentReader(file.getResource(), config);
        vectorStore.add(reader.get());
        return ApiResponse.ok();
    }
}
