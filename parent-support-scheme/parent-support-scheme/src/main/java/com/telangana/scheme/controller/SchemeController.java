package com.telangana.scheme.controller;

import com.telangana.scheme.entity.Employee;
import com.telangana.scheme.entity.Parent;
import com.telangana.scheme.repository.EmployeeRepository;
import com.telangana.scheme.repository.ParentRepository;
import com.telangana.scheme.service.SchemeService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/scheme")
public class SchemeController {

    private final EmployeeRepository employeeRepo;
    private final ParentRepository parentRepo;
    private final SchemeService schemeService;

    public SchemeController(EmployeeRepository employeeRepo,
                            ParentRepository parentRepo,
                            SchemeService schemeService) {
        this.employeeRepo = employeeRepo;
        this.parentRepo = parentRepo;
        this.schemeService = schemeService;
    }

    @PostMapping("/employee")
    public Employee addEmployee(@RequestBody Employee emp) {
        return employeeRepo.save(emp);
    }

    @PostMapping("/parent")
    public Parent addParent(@RequestBody Parent parent) {
        return parentRepo.save(parent);
    }

    @PostMapping("/run/{employeeId}/{parentId}")
    public String runScheme(@PathVariable Long employeeId,
                            @PathVariable Long parentId) {

        Employee emp = employeeRepo.findById(employeeId).orElseThrow();
        Parent parent = parentRepo.findById(parentId).orElseThrow();

        double amount = schemeService.calculateDeduction(emp, parent);

        return "Dear parent ₹" + amount + " transferred to your account,from your son account "+emp.getName();
    }
}

