package com.lk.tms.file.service.client;

import com.lk.tms.file.client.FileClient;
import com.lk.tms.file.service.FileService;
import io.seata.spring.annotation.GlobalTransactional;
import org.apache.dubbo.config.annotation.DubboService;

import java.util.List;

/**
 * @author lk
 * @since 2026-05-14
 */
@DubboService
public class FileClientImpl implements FileClient {
    private final FileService fileService;

    public FileClientImpl(FileService fileService) {
        this.fileService = fileService;
    }

    @Override
    @GlobalTransactional
    public void saveFiles(List<Integer> ids, String moduleName, String moduleId) {
        fileService.saveFiles(ids, moduleName, moduleId);
    }
}