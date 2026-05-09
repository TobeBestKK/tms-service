package com.lk.tms.database;

import com.lk.tms.auth.SecurityUtils;
import com.mybatisflex.annotation.InsertListener;
import com.mybatisflex.annotation.UpdateListener;

import java.time.LocalDateTime;

public class CommonFieldSetter implements InsertListener, UpdateListener {
    @Override
    public void onInsert(Object o) {
        if (o instanceof BaseModel baseModel) {
            LocalDateTime now = LocalDateTime.now();
            String username = SecurityUtils.username();
            baseModel.setCreateTime(now);
            baseModel.setCreateUser(username);
            baseModel.setModifyTime(now);
            baseModel.setModifyUser(username);
        }
    }

    @Override
    public void onUpdate(Object o) {
        if (o instanceof BaseModel baseModel) {
            LocalDateTime now = LocalDateTime.now();
            String username = SecurityUtils.username();
            baseModel.setModifyTime(now);
            baseModel.setModifyUser(username);
        }
    }
}