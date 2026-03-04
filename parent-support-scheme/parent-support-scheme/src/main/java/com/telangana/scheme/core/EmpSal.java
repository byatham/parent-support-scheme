package com.telangana.scheme.core;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class EmpSal {

    private String name;
    private BigDecimal sal;

}
