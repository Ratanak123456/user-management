package dto;

import lombok.Builder;

@Builder
public record PaginationRequest(
        int pageNumber,
        int pageSize
) {}