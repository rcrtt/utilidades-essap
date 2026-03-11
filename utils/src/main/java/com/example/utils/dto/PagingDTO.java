package com.example.utils.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class PagingDTO<T> {
    private List<T> data;
    private int pageNumber;
    private int pageSize;
    private long totalSize;
}
