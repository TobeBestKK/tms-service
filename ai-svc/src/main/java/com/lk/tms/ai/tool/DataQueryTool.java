package com.lk.tms.ai.tool;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.mybatisflex.core.row.Db;
import com.mybatisflex.core.row.Row;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.Map;
import java.util.function.Function;

@Slf4j
public class DataQueryTool implements Function<DataQueryTool.Request, String> {
    private static final Gson GSON = new GsonBuilder().create();

    @Override
    public String apply(Request request) {
        log.info("大模型执行了数据库查询，语句：{}", request.sql);
        List<Row> rows = Db.selectListBySql(request.sql);
        List<Map<String, Object>> data = rows.stream()
                .map(Row::toUnderlineKeysMap)
                .toList();
        return GSON.toJson(Map.of("success", true, "sql", request.sql, "rows", data));
    }

    public record Request(String sql) {

    }
}
