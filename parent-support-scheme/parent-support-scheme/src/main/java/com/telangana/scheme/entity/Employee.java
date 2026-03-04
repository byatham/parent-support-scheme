package com.telangana.scheme.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Employee {

    @Id
    private Long employeeId;
    private String name;
    private String department;
    private Double salary;
    private boolean compliant; // false = not taking care

}
