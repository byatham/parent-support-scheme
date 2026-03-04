package com.telangana.scheme.service;

import com.telangana.scheme.entity.Employee;
import com.telangana.scheme.entity.Parent;
import org.springframework.stereotype.Service;

@Service
public class SchemeService {

    public double calculateDeduction(Employee emp, Parent parent) {
        if (parent.isDependent() && !emp.isCompliant()) {
            return emp.getSalary() * 0.10;
        }
        return 0;
    }
}

