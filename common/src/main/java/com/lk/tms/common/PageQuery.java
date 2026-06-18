package com.lk.tms.common;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
public class PageQuery implements Serializable {
    @Serial
    private static final long serialVersionUID = 20260305L;

    private int pageNumber;

    private int pageSize;
}
