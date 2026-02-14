package db;

import model.entities.Employee;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDb {

    private final List<Employee> employees;

    public EmployeeDb() {
        employees = new ArrayList<>();

        employees.add(new Employee(
                "Ratanak Saren",
                2000.00,
                LocalDate.of(2024, 1, 15),
                LocalDate.of(1990, 5, 20)
        ));

        employees.add(new Employee(
                "Dara Sok",
                1800.50,
                LocalDate.of(2023, 11, 10),
                LocalDate.of(1992, 8, 15)
        ));

        employees.add(new Employee(
                "Vanna Kim",
                2500.75,
                LocalDate.of(2022, 6, 1),
                LocalDate.of(1988, 12, 1)
        ));

        employees.add(new Employee(
                "Sophy Chan",
                3000.00,
                LocalDate.of(2021, 3, 20),
                LocalDate.of(1995, 2, 25)
        ));

        employees.add(new Employee(
                "Piseth Lim",
                2200.25,
                LocalDate.of(2024, 5, 5),
                LocalDate.of(2000, 7, 30)
        ));

        employees.add(new Employee(
                "Nita Heng",
                2700.00,
                LocalDate.now().minusDays(10),
                LocalDate.of(2001, 1, 1)
        ));
    }

    public List<Employee> getEmployees() {
        return employees;
    }
}
