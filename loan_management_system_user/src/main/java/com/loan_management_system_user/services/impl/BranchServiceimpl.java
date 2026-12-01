package com.loan_management_system_user.services.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import com.loan_management_system_user.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.loan_management_system_user.dto.request.CreateBranchRequest;
import com.loan_management_system_user.dto.request.UpdateBranchRequest;
import com.loan_management_system_user.dto.responce.ApiResponse;
import com.loan_management_system_user.dto.responce.BranchResponse;
import com.loan_management_system_user.exception.BadRequestException;
import com.loan_management_system_user.exception.DuplicateResourceException;
import com.loan_management_system_user.mapper.BranchMapper;
import com.loan_management_system_user.modal.Branch;
import com.loan_management_system_user.repository.BranchRepository;
import com.loan_management_system_user.services.BranchService;

import lombok.extern.slf4j.Slf4j;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
public class BranchServiceimpl implements BranchService{
	@Autowired
	private BranchRepository branchRepository;

	@Autowired
	private BranchMapper branchMapper;

	@Override
	public BranchResponse createBranch(CreateBranchRequest request) {

		/*
		 * Check request is null or not
		 */
		if (request == null) {
			throw new BadRequestException("Branch request cannot be null");
		}

		log.info("Creating new Branch with branch code {}", request.getBranchCode());

		/*
		 * Check branch code already exists or not
		 */
		if (branchRepository.existsByBranchCode(request.getBranchCode())) {
			throw new DuplicateResourceException("Branch code already exists");
		}

		log.info("Creating new Branch with branch name {}", request.getBranchName());

		/*
		 * Check branch name already exists or not
		 */
		if (branchRepository.existsByBranchName(request.getBranchName())) {
			throw new DuplicateResourceException("Branch name already exists");
		}

		log.info("Creating new Branch with branch ifscCode {}", request.getIfscCode());

		/*
		 * Check IFSC code already exists or not
		 */
		if (branchRepository.existsByIfscCode(request.getIfscCode())) {
			throw new DuplicateResourceException("IFSC code already exists");
		}

		log.info("Creating new Branch with branch email {}", request.getEmail());

		/*
		 * Check email already exists or not
		 */
		if (branchRepository.existsByEmail(request.getEmail())) {
			throw new DuplicateResourceException("Branch email already exists");
		}

		log.info("Creating new Branch with branch phoneNumber {}", request.getPhoneNumber());

		/*
		 * Check phone number already exists or not
		 */
		if (branchRepository.existsByPhoneNumber(request.getPhoneNumber())) {
			throw new DuplicateResourceException("Branch mobile number already exists");
		}

		/*
		 * Map request to Entity
		 */
		Branch branch = branchMapper.toEntity(request);

		/*
		 * Set branch by default active true
		 */
		branch.setActive(true);

		/*
		 * Save data in database
		 */
		Branch newBranch = branchRepository.save(branch);

		/*
		 * Add log for create branch successful
		 */
		log.info("Branch created successfully with branch code {}", newBranch.getBranchCode());

		return branchMapper.toResponse(newBranch);
	}


	@Override
	public BranchResponse updateBranch(Long id, UpdateBranchRequest request) {
		if(request==null){
			throw new BadRequestException("Branch cannot be null");
		}
		Branch branch = branchRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException(
						"Branch not found for given id: " + id));
		/*
		 * Check IFSC code duplicate or not
		 */
		if (request.getIfscCode() != null
				&& !request.getIfscCode().equals(branch.getIfscCode())
				&& branchRepository.existsByIfscCode(request.getIfscCode())) {

			throw new DuplicateResourceException(
					"IFSC code already exists, enter unique IFSC code");
		}
		/*
		 * Check email duplicate or not
		 */
		if (request.getEmail() != null
				&& !request.getEmail().equals(branch.getEmail())
				&& branchRepository.existsByEmail(request.getEmail())) {

			throw new DuplicateResourceException(
					"Email already exists, enter unique email");
		}
		/*
		 * Check phone number duplicate or not
		 */
		if (request.getPhoneNumber() != null
				&& !request.getPhoneNumber().equals(branch.getPhoneNumber())
				&& branchRepository.existsByPhoneNumber(request.getPhoneNumber())) {

			throw new DuplicateResourceException(
					"Phone number already exists, enter new phone number");
		}
		/*
		 * Set updated values
		 */
		if (request.getIfscCode() != null) {
			branch.setIfscCode(request.getIfscCode());
		}

		if (request.getEmail() != null) {
			branch.setEmail(request.getEmail());
		}

		if (request.getPhoneNumber() != null) {
			branch.setPhoneNumber(request.getPhoneNumber());
		}

		Branch updatedBranch = branchRepository.save(branch);

		log.info("Branch updated successfully with id {}", id);

		return branchMapper.toResponse(updatedBranch);

	}

	@Override
	@Transactional(readOnly = true)
	public BranchResponse getBranchById(Long id) {

		log.info("Branch details using id : {}",id);

		Branch branch= branchRepository.findById(id).orElseThrow(() ->
				new ResourceNotFoundException(
						"User not found for given id: " + id));;

		return branchMapper.toResponse(branch);
	}

	@Override
	public List<BranchResponse> getAllBranches() {
		log.info("Get all branch details");
		return branchRepository.findAll().stream().map(branchMapper::toResponse).collect(Collectors.toList());

	}

	@Override
	public ApiResponse deleteBranch(Long id) {

		log.info("Delete branch using branch id: {}", id);

		Branch branch = branchRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException(
						"Branch not found with id: " + id
				));

		// Soft delete (deactivate branch)
		branch.setActive(false);

		branchRepository.save(branch);

		return ApiResponse.builder()
				.status(200)
				.message("Branch deleted successfully")
				.timestamp(LocalDateTime.now())
				.build();
	}

	@Override
	public ApiResponse activateBranch(Long id) {

		log.info("Activate branch using branch id: {}", id);

		Branch branch = branchRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException(
						"Branch not found with id: " + id
				));

		branch.setActive(true);

		branchRepository.save(branch);

		return ApiResponse.builder()
				.status(200)
				.message("Branch activated successfully")
				.timestamp(LocalDateTime.now())
				.build();
	}

	@Override
	public ApiResponse deActivateBranch(Long id) {

		log.info("deActivate branch using branch id : {}",id);

		Branch branch = branchRepository.findById(id).orElseThrow(()->
				new ResourceNotFoundException("Branch not found in particular id :{}"+id));

		branch.setActive(false);
		return ApiResponse
				.builder()
				.status(200)
				.message("deActivate Branch successfully")
				.timestamp(LocalDateTime.now())
				.build();
	}

}
