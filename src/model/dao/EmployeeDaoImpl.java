package model.dao;

import db.EmployeeDb;
import model.entities.Employee;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class EmployeeDaoImpl implements EmployeeDao {

    private final EmployeeDb employeeDb;

    public EmployeeDaoImpl(EmployeeDb employeeDb) {
        this.employeeDb = employeeDb;
    }

    @Override
    public Employee save(Employee employee) {
        employeeDb.getEmployees().add(employee);
        return employee;
    }

    @Override
    public List<Employee> getAll() {
        return employeeDb.getEmployees();
    }

    @Override
    public List<Employee> getAllPaginated(int pageNumber, int pageSize) {
        int skip = (pageNumber - 1) * pageSize;
        return employeeDb.getEmployees().stream()
                .skip(skip)
                .limit(pageSize)
                .collect(Collectors.toList());
    }

    @Override
    public Employee update(Employee employee) {
        Optional<Employee> optionalEmployee = findById(employee.getId());
        if (optionalEmployee.isPresent()){
            Employee existingEmployee = optionalEmployee.get();
            existingEmployee.setFullName(employee.getFullName());
            existingEmployee.setSalary(employee.getSalary());
            existingEmployee.setUpdatedAt(LocalDateTime.now());
            return existingEmployee;
        }
        throw new IllegalArgumentException("Employee with ID " + employee.getId() + " not found.");
    }

    @Override
    public Optional<Employee> findById(Long id) {
        return employeeDb.getEmployees().stream()
                .filter(e -> e.getId().equals(id))
                .findFirst();
    }

    @Override
    public void deleteById(Long id) {
        employeeDb.getEmployees().removeIf(employee -> employee.getId().equals(id));
    }
}