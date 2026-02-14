package dto;

import lombok.Builder;

@Builder
public record EmployeeUpdateRequest(
        String fullName,
        Double salary
) {
}
