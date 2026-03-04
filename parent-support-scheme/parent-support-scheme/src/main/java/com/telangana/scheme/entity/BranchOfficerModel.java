package com.telangana.scheme.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "branch_officers")
@Getter
@Setter
@Builder               // Generates the builder
@NoArgsConstructor    // Required by JPA
@AllArgsConstructor
public class BranchOfficerModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JsonProperty("sl_no")
    private Integer slNo;

    private String zone;
    private String division;

    @JsonProperty("branch_name")
    private String branchName;

    @JsonProperty("branch_code")
    private String branchCode;

    @JsonProperty("officer_name_designation")
    private String officerNameDesignation;

    private String telephone;
    private String email;

}