package com.lk.tms.file.entity;

import com.lk.tms.database.BaseModel;
import com.lk.tms.database.CommonFieldSetter;
import com.mybatisflex.annotation.Table;
import lombok.*;

import java.io.Serializable;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Table(value = "base_file", onInsert = CommonFieldSetter.class, onUpdate = CommonFieldSetter.class)
public class File extends BaseModel implements Serializable {

    private static final long serialVersionUID = 1L;

    private String originalFileName;

    private String storageFileName;

    private String moduleName;

    private String modulePrimaryKey;

    private String storagePrefix;

    private Long fileSize;

    private String contentType;

}
