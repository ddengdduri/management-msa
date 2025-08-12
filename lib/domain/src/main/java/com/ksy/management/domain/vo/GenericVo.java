package com.ksy.management.domain.vo;

import java.util.ArrayList;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GenericVo<T> {
    private String code;
    private String message;
    private int recordCount;

    private List<T> rows;

    public GenericVo() {
    }

    public GenericVo(List<T> rows) {
        this.rows = rows;
    }

    public GenericVo(T t) {
        List<T> rows = new ArrayList<T>();
        rows.add(t);
        this.rows = rows;
    }
} 