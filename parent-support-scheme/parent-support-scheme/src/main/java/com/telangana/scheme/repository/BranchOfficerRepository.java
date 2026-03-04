package com.telangana.scheme.repository;

import com.telangana.scheme.entity.BranchOfficerDTO;
import com.telangana.scheme.entity.BranchOfficerModel;
import com.telangana.scheme.entity.CustomBranchOfficerDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BranchOfficerRepository extends JpaRepository<BranchOfficerModel, Long> {

    List<BranchOfficerModel> findByDivisionIgnoreCase(String division);
    @Query("SELECT new com.telangana.scheme.entity.CustomBranchOfficerDTO(b.officerNameDesignation," +
            " b.branchName, b.branchCode,b.division,b.zone) " +
            "FROM BranchOfficerModel b WHERE b.branchName = :branchName")
    CustomBranchOfficerDTO findBranchInfo(String branchName);
}
