package com.ksy.management.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RequestDto {
    private int pageIndex;
    private int pageSize;

    private int recordCount;

    private String searchType;
    private String searchText;

    @Builder.Default
    private String orderName = "id";

    @Builder.Default
    private String orderDir = "asc";
} 