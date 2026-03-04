package com.telangana.scheme.entity;

import lombok.Data;

@Data
public class BranchOfficerDTO {

    private Long id;
    private Integer slNo;

    private String zone;
    private String division;

    private String branchName;

    private String branchCode;
    private String officerNameDesignation;

    private String telephone;
    private String email;

}