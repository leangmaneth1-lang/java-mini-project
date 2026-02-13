package dto;

import java.util.List;

public record PaginationResponse<T>(
        List<T> data,
        int offset,
        int limit,
        int totalRecords,
        int totalPages
) {}