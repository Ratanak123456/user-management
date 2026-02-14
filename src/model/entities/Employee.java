package model.entities;

import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Random;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class Employee {
    private Long id ;
    private String fullName;
    private Double salary;
    private LocalDate hireDate;
    private LocalDate birthDate;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Employee(String fullName, Double salary, LocalDate hireDate, LocalDate birthDate){
        this.id = new Random().nextLong(999);
        this.fullName = fullName;
        this.salary = salary;
        this.hireDate = hireDate;
        this.birthDate = birthDate;
        this.isActive = true;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
}
