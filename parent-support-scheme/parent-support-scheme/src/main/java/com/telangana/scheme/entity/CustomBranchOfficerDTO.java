package com.telangana.scheme.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomBranchOfficerDTO {

    private String officerNameDesignation;
    private String branchName;
    private String branchCode;
    private String division;
    private String zone;
}