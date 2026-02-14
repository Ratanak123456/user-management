package model.service;

import dto.EmployeeCreateDto;
import dto.EmployeeResponse;

import java.util.List;

import dto.EmployeeUpdateRequest;

public interface EmployeeService {
    EmployeeResponse createEmployee(EmployeeCreateDto employeeCreateDto);

    List<EmployeeResponse> getAllEmployees();

    EmployeeResponse updateEmployee(Long id, EmployeeUpdateRequest employeeUpdateRequest);

    void deleteEmployee(Long id);

}
