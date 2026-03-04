package com.telangana.scheme.service;

import com.telangana.scheme.entity.BranchOfficerModel;
import com.telangana.scheme.entity.CustomBranchOfficerDTO;
import com.telangana.scheme.entity.Employee;
import com.telangana.scheme.entity.Parent;
import com.telangana.scheme.repository.BranchOfficerRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class BranchLocateService {

    final BranchOfficerRepository branchOfficerRepository;

    public BranchLocateService(BranchOfficerRepository branchOfficerRepository)
    {
        this.branchOfficerRepository=branchOfficerRepository;
    }

    @Cacheable(value = "branches", key = "'all'")
   public List<BranchOfficerModel> getAll()
   {
     log.info("inside getAll() Branches :: ");
     return branchOfficerRepository.findAll();
   }

}

