package com.lk.tms.file.controller;

import com.lk.tms.common.ApiResponse;
import com.lk.tms.file.service.FileService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Tag(name = "文件管理")
@RestController
@RequestMapping("/v1/file")
public class FileController {
    private final FileService fileService;

    public FileController(FileService fileService) {
        this.fileService = fileService;
    }

    @Operation(summary = "文件上传")
    @PostMapping("/uploading")
    public ApiResponse<Integer> upload(@RequestParam("file") MultipartFile multipartFile) {
        return ApiResponse.ok(fileService.upload(multipartFile));
    }

    @Operation(summary = "文件下载")
    @GetMapping("/downloading")
    public void download(@RequestParam("id") Integer id, HttpServletResponse response) {
        fileService.download(id, response);
    }

    @Operation(summary = "删除文件")
    @DeleteMapping
    public ApiResponse<Void> delete(@RequestParam("id") Integer id) {
        fileService.delete(id);
        return ApiResponse.ok();
    }
}
