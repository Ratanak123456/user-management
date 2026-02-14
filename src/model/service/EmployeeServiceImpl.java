package model.service;

import dto.EmployeeCreateDto;
import dto.EmployeeResponse;
import dto.EmployeeUpdateRequest;
import dto.PaginatedResponse;
import exception.EmployeeException;
import mapper.EmployeeMapper;
import model.dao.EmployeeDao;
import model.entities.Employee;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public class EmployeeServiceImpl implements EmployeeService{
    private final EmployeeDao employeeDao;
    private final EmployeeMapper employeeMapper;

    public EmployeeServiceImpl(EmployeeDao employeeDao, EmployeeMapper employeeMapper) {
        this.employeeDao = employeeDao;
        this.employeeMapper = employeeMapper;
    }

    @Override
    public EmployeeResponse createEmployee(EmployeeCreateDto employeeCreateDto) {
        // validation (unchanged)
        if (employeeCreateDto.fullname() == null || employeeCreateDto.fullname().isBlank()){
            throw new EmployeeException("Fullname cannot be empty.");
        }
        if (employeeCreateDto.fullname().length() < 3 || employeeCreateDto.fullname().length() > 100){
            throw new EmployeeException("Fullname must be between 3 and 100 characters.");
        }
        if (employeeCreateDto.salary() == null || employeeCreateDto.salary() <= 0){
            throw new EmployeeException("Salary must be a positive value.");
        }
        if (employeeCreateDto.hireDate() == null){
            throw new EmployeeException("Hire date cannot be empty.");
        }
        if (employeeCreateDto.hireDate().isAfter(LocalDate.now())){
            throw new EmployeeException("Hire date cannot be in the future.");
        }
        if (employeeCreateDto.birthDate() == null){
            throw new EmployeeException("Birth date cannot be empty.");
        }
        if (employeeCreateDto.birthDate().isAfter(LocalDate.now())){
            throw new EmployeeException("Birth date cannot be in the future.");
        }
        if (employeeCreateDto.birthDate().plusYears(18).isAfter(LocalDate.now())){
            throw new EmployeeException("Employee must be at least 18 years old.");
        }

        Employee employee = employeeMapper.fromEmployeeCreateDto(employeeCreateDto);
        return employeeMapper.toEmployeeResponse(employeeDao.save(employee));
    }

    @Override
    public List<EmployeeResponse> getAllEmployees() {
        return employeeDao.getAll().stream()
                .map(employeeMapper::toEmployeeResponse)
                .toList();
    }

    @Override
    public PaginatedResponse<EmployeeResponse> getAllEmployeesPaginated(int pageNumber, int pageSize) {
        if (pageNumber < 1) pageNumber = 1;
        if (pageSize < 1) pageSize = 5;

        List<Employee> paginatedEmployees = employeeDao.getAllPaginated(pageNumber, pageSize);
        List<EmployeeResponse> content = paginatedEmployees.stream()
                .map(employeeMapper::toEmployeeResponse)
                .collect(Collectors.toList());

        long totalElements = employeeDao.getAll().size();
        int totalPages = (int) Math.ceil((double) totalElements / pageSize);

        return new PaginatedResponse<>(content, pageNumber, pageSize, totalElements, totalPages);
    }

    @Override
    public EmployeeResponse updateEmployee(Long id, EmployeeUpdateRequest employeeUpdateRequest) {
        Employee employeeToUpdate = employeeDao.findById(id)
                .orElseThrow(() -> new EmployeeException("Employee with ID " + id + " not found."));

        if (employeeUpdateRequest.fullName() != null) {
            if (employeeUpdateRequest.fullName().isBlank()) {
                throw new EmployeeException("Fullname cannot be empty.");
            }
            if (employeeUpdateRequest.fullName().length() < 3 || employeeUpdateRequest.fullName().length() > 100) {
                throw new EmployeeException("Fullname must be between 3 and 100 characters.");
            }
            employeeToUpdate.setFullName(employeeUpdateRequest.fullName());
        }
        if (employeeUpdateRequest.salary() != null) {
            if (employeeUpdateRequest.salary() <= 0) {
                throw new EmployeeException("Salary must be a positive value.");
            }
            employeeToUpdate.setSalary(employeeUpdateRequest.salary());
        }
        employeeToUpdate.setUpdatedAt(LocalDateTime.now());

        Employee updatedEmployee = employeeDao.update(employeeToUpdate);
        return employeeMapper.toEmployeeResponse(updatedEmployee);
    }

    @Override
    public void deleteEmployee(Long id) {
        if (employeeDao.findById(id).isEmpty()) {
            throw new EmployeeException("Employee with ID " + id + " not found.");
        }
        employeeDao.deleteById(id);
    }
}