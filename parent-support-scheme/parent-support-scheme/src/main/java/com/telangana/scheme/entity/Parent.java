package com.telangana.scheme.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Parent {

    @Id
    private Long parentId;
    private Long employeeId;
    private String name;
    private int age;
    private String bankAccount;
    private boolean dependent;

}

