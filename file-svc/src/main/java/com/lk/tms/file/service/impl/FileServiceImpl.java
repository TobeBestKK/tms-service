package com.lk.tms.file.service.impl;

import com.lk.tms.common.autoconfig.MinioProperties;
import com.lk.tms.file.entity.File;
import com.lk.tms.file.mapper.FileMapper;
import com.lk.tms.file.service.FileService;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import io.minio.*;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.Assert;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class FileServiceImpl extends ServiceImpl<FileMapper, File> implements FileService {
    private final MinioClient client;
    private final MinioProperties properties;

    public FileServiceImpl(MinioClient client, MinioProperties properties) {
        this.client = client;
        this.properties = properties;
    }

    @Override
    @Transactional
    public Integer upload(MultipartFile multipartFile) {
        Assert.notNull(multipartFile, "上传文件不能为空");
        Assert.isTrue(!multipartFile.isEmpty(), "上传文件不能为空");
        LocalDate now = LocalDate.now();
        String prefix = now.getYear() + "/" + now.getMonthValue() + "/" + now.getDayOfMonth();
        String originalFileName = multipartFile.getOriginalFilename();
        String extension = StringUtils.getFilenameExtension(originalFileName);
        String storageFileName = prefix + "/" + UUID.randomUUID()
                + (StringUtils.hasText(extension) ? "." + extension : "");
        File file = File.builder()
                .originalFileName(originalFileName)
                .storagePrefix(prefix)
                .storageFileName(storageFileName)
                .fileSize(multipartFile.getSize())
                .contentType(multipartFile.getContentType()).build();
        save(file);
        try {
            client.putObject(PutObjectArgs.builder()
                    .bucket(properties.getBucketName())
                    .object(file.getStorageFileName())
                    .stream(multipartFile.getInputStream(), multipartFile.getSize(), 0L)
                    .build());
        } catch (Exception e) {
            throw new RuntimeException("上传文件异常");
        }
        return file.getId();
    }

    @Override
    @Transactional
    public void saveFiles(List<Integer> ids, String moduleName, String moduleId) {
        ids.forEach(id -> {
            File file = getById(id);
            Assert.notNull(file, "文件不存在");
            if (StringUtils.hasText(file.getModuleName()) || StringUtils.hasText(file.getModulePrimaryKey())) {
                throw new IllegalArgumentException("文件已被其他数据绑定");
            }
            file.setModuleName(moduleName);
            file.setModulePrimaryKey(moduleId);
            updateById(file);
        });
    }

    @Override
    public void download(Integer id, HttpServletResponse response) {
        File file = getById(id);
        Assert.notNull(file, "文件不存在");
        try {
            GetObjectResponse object = client.getObject(GetObjectArgs.builder()
                    .bucket(properties.getBucketName())
                    .object(file.getStorageFileName()).build());
            byte[] bytes = object.readAllBytes();
            ServletOutputStream outputStream = response.getOutputStream();
            response.setContentType(file.getContentType());
            response.setContentLength(bytes.length);
            response.setCharacterEncoding(StandardCharsets.UTF_8.name());
            outputStream.write(bytes);
        } catch (Exception e) {
            throw new RuntimeException("下载文件异常", e);
        }
    }

    @Override
    @Transactional
    public void delete(Integer id) {
        File file = getById(id);
        if (file == null) {
            return;
        }
        removeById(id);
        try {
            client.removeObject(RemoveObjectArgs.builder()
                    .bucket(properties.getBucketName())
                    .object(file.getStorageFileName()).build());
        } catch (Exception e) {
            throw new RuntimeException("删除文件异常", e);
        }
    }
}
