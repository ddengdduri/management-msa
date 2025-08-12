package com.ksy.management.user_service.config.provider;

import java.util.Comparator;
import com.ksy.management.domain.vo.ComboVo;

public class MessageSourceLoaderSort implements Comparator<ComboVo> {
    @Override
    public int compare(ComboVo vo1, ComboVo vo2) {
        return vo1.getValue().compareTo(vo2.getValue());
    }
}
