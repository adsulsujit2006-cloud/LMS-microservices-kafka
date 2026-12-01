
package com.loan_management_system_user.controller;

import com.loan_management_system_user.dto.request.UpdateBranchRequest;
import com.loan_management_system_user.dto.responce.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.loan_management_system_user.dto.request.CreateBranchRequest;
import com.loan_management_system_user.dto.responce.BranchResponse;
import com.loan_management_system_user.services.BranchService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@RestController
@RequestMapping("/api/v1/branches")
@RequiredArgsConstructor
@Slf4j
public class BranchController {

    private final BranchService branchService;

    /*
     * REST API : Register bank branch with required details
     */
    @PostMapping("/register")
    public ResponseEntity<BranchResponse> createBranch(
            @RequestBody CreateBranchRequest request) {

        log.info("REST Request: Create Branch");

        BranchResponse response = branchService.createBranch(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BranchResponse> getBranchDetailsById(@PathVariable Long id){
        log.info("REST Request : get branch details using id : {}",id);

        BranchResponse response  = branchService.getBranchById(id);

        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @GetMapping("/")
    public ResponseEntity<List<BranchResponse>> getAllBranch(){
        log.info("REST Request : Get all branch details");

        List<BranchResponse> branches = branchService.getAllBranches();
        return new ResponseEntity<List<BranchResponse>>(branches,HttpStatus.OK);

    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse> deleteBranch(@PathVariable Long id){
        log.info("REST Request : soft delete branch using id : {}",id);

        ApiResponse response = branchService.deleteBranch(id);

        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @GetMapping("/active/{id}")
    public ResponseEntity<ApiResponse> activeBranch(@PathVariable Long id){

        log.info("REST Request : Active branch using id : {}",id);

        ApiResponse response = branchService.activateBranch(id);

        return new ResponseEntity<>(response,HttpStatus.OK);
    }
    /*
     * REST API : Update branch details using branch id
     */
    @PutMapping("/{id}")
    public ResponseEntity<BranchResponse> updateBranch(@PathVariable Long id,
                                                       @RequestBody UpdateBranchRequest request) {

        log.info("REST Request : Update Branch {}", id);

        return ResponseEntity.ok(branchService.updateBranch(id, request));
    }




}

