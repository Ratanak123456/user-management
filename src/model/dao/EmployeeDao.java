package model.dao;

import model.entities.Employee;

import java.util.List;

import java.util.Optional;

public interface EmployeeDao {
    Employee save(Employee employee);

    List<Employee> getAll();
    Employee update(Employee employee);
    Optional<Employee> findById(Long id);
    void deleteById(Long id);
}
