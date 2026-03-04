package com.telangana.scheme.controller;

import com.telangana.scheme.entity.*;
import com.telangana.scheme.repository.BranchOfficerRepository;
import com.telangana.scheme.repository.EmployeeRepository;
import com.telangana.scheme.repository.ParentRepository;
import com.telangana.scheme.service.BranchLocateService;
import com.telangana.scheme.service.SchemeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@RestController
@RequestMapping("/policy")
@Slf4j
public class BranchController {

private BranchOfficerRepository branchOfficerRepository;
private BranchLocateService branchLocateService;
    public BranchController(BranchOfficerRepository branchOfficerRepository,
                            BranchLocateService branchLocateService) {
        this.branchOfficerRepository = branchOfficerRepository;
        this.branchLocateService=branchLocateService;
    }

    @GetMapping("/branches")
    public List<BranchOfficerModel> getAllBranches3() {
        log.info("BranchController >>>>getAllBranches () ");
        List<BranchOfficerModel> allBranches = branchOfficerRepository.findAll();

        logBranches(allBranches);

        return allBranches;
    }

    //without multi threading. duration_ms=87
   /* public void logBranches(List<BranchOfficerModel> allBranches) {
        long startTime = System.currentTimeMillis();
        allBranches.forEach(branch -> {
           //  if(branch.getBranchName().equals("WANAPARTHY"))

            log.info("Branch Record: slNo={}, division={}, branchName={}, branchCode={},officerNameDesignation={}," +
                            "telephone={},email={}",
                    branch.getSlNo(),
                    branch.getDivision(),
                    branch.getBranchName(),
                    branch.getBranchCode(),
                    branch.getOfficerNameDesignation(),
                    branch.getTelephone(),
                    branch.getEmail());
        });
        long endTime = System.currentTimeMillis(); // Capture end
        long duration = endTime - startTime; // Calculate difference

        // Log with a clear label for Grafana
        log.info("Branch sync completed. count={} duration_ms={}", allBranches.size(), duration);
    }*/
// wth  CompletableFuture duration_ms=129
    public void logBranches(List<BranchOfficerModel> allBranches) {
        long startTime = System.currentTimeMillis();

        // 1. Create a thread pool (size 10 is usually safe for logging tasks)
        ExecutorService executor = Executors.newFixedThreadPool(10);

        try {
            // 2. Map each branch to a task
            List<CompletableFuture<Void>> futures = allBranches.stream()
                    .map(branch -> CompletableFuture.runAsync(() -> {
                        // Formatting and logging happens in a background thread
                        log.info("Branch Record: slNo={}, division={}, branchName={}, branchCode={}, officerNameDesignation={}, telephone={}, email={}",
                                branch.getSlNo(),
                                branch.getDivision(),
                                branch.getBranchName(),
                                branch.getBranchCode(),
                                branch.getOfficerNameDesignation(),
                                branch.getTelephone(),
                                branch.getEmail());
                    }, executor))
                    .toList();

            // 3. Wait for all threads to finish their work
            CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();

        } finally {
            // 4. Always shut down your executor to prevent memory leaks
            executor.shutdown();
        }

        long duration = System.currentTimeMillis() - startTime;
        log.info("Branch sync completed. count={} duration_ms={}", allBranches.size(), duration);
    }

    @GetMapping("/locate")
    CustomBranchOfficerDTO getBranchInfo(@RequestParam String branchName)
    {
        return branchOfficerRepository.findBranchInfo(branchName);
    }

    @GetMapping("/all/branches")
    List<BranchOfficerModel> getAllBranches()
    {
        return branchLocateService.getAll();
    }
}

