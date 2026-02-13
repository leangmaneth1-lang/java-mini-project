package dto;

public record PaginationRequest(
        int offset,
        int limit
) {
    public PaginationRequest {
        if (offset < 0) {
            throw new IllegalArgumentException("Offset cannot be negative");
        }
        if (limit <= 0) {
            throw new IllegalArgumentException("Limit must be greater than 0");
        }
    }
}