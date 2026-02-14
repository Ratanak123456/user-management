package dto;

import lombok.Builder;

import java.time.LocalDate;
@Builder
public record EmployeeCreateDto(

        String fullname,

        Double salary,

        LocalDate hireDate,
        LocalDate birthDate
) {
}