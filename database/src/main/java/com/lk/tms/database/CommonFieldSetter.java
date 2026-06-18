package com.lk.tms.database;

import com.mybatisflex.annotation.InsertListener;
import com.mybatisflex.annotation.UpdateListener;
import com.lk.tms.common.UserContextHolder;

import java.time.LocalDateTime;

public class CommonFieldSetter implements InsertListener, UpdateListener {
    private static String username() {
        return UserContextHolder.get().getUsername();
    }

    @Override
    public void onInsert(Object o) {
        if (o instanceof BaseModel baseModel) {
            LocalDateTime now = LocalDateTime.now();
            String username = username();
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
            String username = username();
            baseModel.setModifyTime(now);
            baseModel.setModifyUser(username);
        }
    }
}
