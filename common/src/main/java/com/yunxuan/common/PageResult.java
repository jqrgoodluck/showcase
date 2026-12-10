package com.yunxuan.common;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

/**
 * 通用分页结果。
 */
@Data
@AllArgsConstructor
public class PageResult<T> {
    private List<T> records;
    private long total;
    private int pageNo;
    private int pageSize;

    public static <T> PageResult<T> of(List<T> all, int pageNo, int pageSize) {
        int from = Math.max(0, (pageNo - 1) * pageSize);
        int to = Math.min(all.size(), from + pageSize);
        List<T> slice = from >= all.size() ? List.of() : all.subList(from, to);
        return new PageResult<>(List.copyOf(slice), all.size(), pageNo, pageSize);
    }
}
