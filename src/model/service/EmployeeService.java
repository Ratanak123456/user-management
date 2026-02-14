package model.service;

import dto.EmployeeCreateDto;
import dto.EmployeeResponse;
import dto.EmployeeUpdateRequest;
import dto.PaginatedResponse;
import java.util.List;

public interface EmployeeService {
    EmployeeResponse createEmployee(EmployeeCreateDto employeeCreateDto);
    List<EmployeeResponse> getAllEmployees();
    PaginatedResponse<EmployeeResponse> getAllEmployeesPaginated(int pageNumber, int pageSize);
    EmployeeResponse updateEmployee(Long id, EmployeeUpdateRequest employeeUpdateRequest);
    void deleteEmployee(Long id);
}