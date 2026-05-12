package com.lk.tms.file.service;

import com.lk.tms.file.entity.File;
import com.mybatisflex.core.service.IService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface FileService extends IService<File> {

    Integer upload(MultipartFile multipartFile);

    void saveFiles(List<Integer> ids, String moduleName, String moduleId);

    void download(Integer id, HttpServletResponse response);

    void delete(Integer id);
}
