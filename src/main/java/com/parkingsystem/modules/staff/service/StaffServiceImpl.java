package com.parkingsystem.modules.staff.service;

import com.parkingsystem.common.exception.InvalidRequestException;
import com.parkingsystem.common.exception.InvalidStateTransitionException;
import com.parkingsystem.common.exception.ResourceDuplicateException;
import com.parkingsystem.common.exception.ResourceNotFoundException;
import com.parkingsystem.common.util.StringUtils;
import com.parkingsystem.modules.account.entity.Account;
import com.parkingsystem.modules.account.service.AccountService;
import com.parkingsystem.modules.staff.dto.request.*;
import com.parkingsystem.modules.staff.dto.response.StaffResponse;
import com.parkingsystem.modules.staff.entity.Staff;
import com.parkingsystem.modules.staff.entity.enumerate.StaffStatus;
import com.parkingsystem.modules.staff.mapper.StaffMapper;
import com.parkingsystem.modules.staff.repository.StaffRepository;
import com.parkingsystem.modules.staff.specification.StaffSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.AuditorAware;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.util.Objects;

import static com.parkingsystem.common.util.UserDetailUtil.getCurrentUserDetails;

@Service
@RequiredArgsConstructor
public class StaffServiceImpl  implements StaffService{

    private final StaffRepository staffRepository;
    private final StaffMapper staffMapper;
    private final AuditorAware<Long> auditorProvider;
    private final AccountService accountService;


    @Override
    @Transactional(readOnly = true)
    public Page<StaffResponse> getAll(Pageable pageable, StaffFilterRequest request) {

        Specification<Staff> spec = StaffSpecification.notDeleted();
        if(request != null) {
            if (request.hiredFrom() != null && request.hiredTo() != null
                    && request.hiredFrom().isAfter(request.hiredTo())) {
                throw new InvalidRequestException("Hired from cannot be after Hired to");
            }
            if (request.birthdayFrom() != null && request.birthdayTo() != null
                    && request.birthdayFrom().isAfter(request.birthdayTo())) {
                throw new InvalidRequestException("Birthday from cannot be after Birthday to");
            }
            spec = spec
                    .and(StaffSpecification.hasKeyword(request.keyword()))
                    .and(StaffSpecification.hasStatus(request.status()))
                    .and(StaffSpecification.hasHiredRange(request.hiredFrom(), request.hiredTo()))
                    .and(StaffSpecification.hasBirthdayRange(request.birthdayFrom(), request.birthdayTo()));
        }
        return staffRepository.findAll(spec,pageable).map(staffMapper::toResponse);

    }

    @Transactional(readOnly = true)
    @Override
    public StaffResponse getById(Long id) {
        return staffMapper.toResponse(findNonDeletedStaffOrThrow(id));
    }

    @Override
    @Transactional(readOnly = true)
    public StaffResponse getMyProfile() {
        Long accountId = getCurrentUserDetails().getId();
        Staff currentStaff = findNonDeletedStaffByAccountIdOrThrow(accountId);
        return staffMapper.toResponse(currentStaff);
    }

    @Override
    @Transactional
    public StaffResponse create(StaffRequest staffRequest) {
        Long accountId = staffRequest.accountId();
        Account account = accountService.getActiveStaffAccountOrThrow(accountId);
        if(staffRepository.existsByAccountIdAndRemovedAtIsNull(accountId)){
            throw new ResourceDuplicateException("Account with id " + accountId + " already exists staff profile");
        }
        String normalizedName = StringUtils.normalizeFullName(staffRequest.name());
        String normalizedEmail = StringUtils.normalizeLower(staffRequest.email());
        if (staffRepository.existsByEmailAndRemovedAtIsNull(normalizedEmail)) {
            throw new ResourceDuplicateException("Email already exists");
        }
        if (staffRequest.phone() != null && staffRepository.existsByPhoneAndRemovedAtIsNull(staffRequest.phone())) {
            throw new ResourceDuplicateException("Phone already exists");
        }
        Staff staff = staffMapper.toEntity(staffRequest);
        staff.setAccount(account);
        staff.setEmail(normalizedEmail);
        staff.setName(normalizedName);
        staff.setStatus(StaffStatus.ACTIVE);
        return staffMapper.toResponse(staffRepository.save(staff));

    }

    @Override
    @Transactional
    public StaffResponse update(StaffUpdateRequest request, Long id) {
        Staff staff = findNonDeletedStaffOrThrow(id);
        if(staff.getStatus() == StaffStatus.SUSPENDED) {
            throw new InvalidRequestException("Can not update suspended staff");
        }
        ChangeProfileRequest changeProfileRequest = new ChangeProfileRequest(request.email(), request.phone(),request.dateOfBirth(),request.address());
        Staff updatedStaff = applyGeneralUpdate(staff, changeProfileRequest);
        if(request.name() != null) {
            String normalizedName = StringUtils.normalizeFullName(request.name());
            updatedStaff.setName(normalizedName);
        }
        if(request.gender() != null) {
            updatedStaff.setGender(request.gender());
        }
        if(request.hiredDate() != null) {
            updatedStaff.setHiredDate(request.hiredDate());
        }
        return staffMapper.toResponse(staffRepository.save(updatedStaff));
    }

    @Override
    @Transactional
    public StaffResponse changeStatus(Long id, ChangeStatusRequest changeStatusRequest) {
        Staff staff = findNonDeletedStaffOrThrow(id);
        if(staff.getStatus() != changeStatusRequest.status()) {
            staff.setStatus(changeStatusRequest.status());
        }
        return staffMapper.toResponse(staffRepository.save(staff));
    }

    @Override
    @Transactional
    public StaffResponse changeProfile(ChangeProfileRequest changeProfileRequest) {
        Long currentAccountId = getCurrentUserDetails().getId();
        Staff currentStaff = findNonDeletedStaffByAccountIdOrThrow(currentAccountId);
        Staff updatedStaff = applyGeneralUpdate(currentStaff, changeProfileRequest);
        return staffMapper.toResponse(staffRepository.save(updatedStaff));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Staff staff = findNonDeletedStaffOrThrow(id);
        Long currentAccountId = auditorProvider.getCurrentAuditor().orElse(null);
        staff.softDelete(currentAccountId);
    }

    //======================================================== HELPER ==================================================

    private Staff findNonDeletedStaffOrThrow(Long id){
        return staffRepository.findByIdAndRemovedAtIsNull(id).orElseThrow(()-> new ResourceNotFoundException("Staff not found with id: "+id));
    }

    private Staff findNonDeletedStaffByAccountIdOrThrow(Long id){
        return staffRepository.findByAccountIdAndRemovedAtIsNull(id).orElseThrow(()-> new ResourceNotFoundException("Staff not found with account id: "+id));
    }

    private Staff applyGeneralUpdate(Staff staff, ChangeProfileRequest changeProfileRequest) {
        if(changeProfileRequest.phone() != null){
            String normalizedPhone = StringUtils.trimToNull(changeProfileRequest.phone());
            if(normalizedPhone != null && !Objects.equals(normalizedPhone, staff.getPhone()) &&
                    staffRepository.existsByPhoneAndIdNotAndRemovedAtIsNull(normalizedPhone, staff.getId())){
                throw new ResourceDuplicateException("Phone already exists");
            }
            staff.setPhone(normalizedPhone);
        }
        if(changeProfileRequest.email() != null){
            String normalizedEmail = StringUtils.normalizeLower(changeProfileRequest.email());
            if(!normalizedEmail.equals(staff.getEmail()) && staffRepository.existsByEmailAndIdNotAndRemovedAtIsNull(normalizedEmail,staff.getId())){
                throw new ResourceDuplicateException("Email already exists");
            }
            staff.setEmail(normalizedEmail);
        }
        if(changeProfileRequest.address() != null){
            String normalizedAddress = StringUtils.trimToNull(changeProfileRequest.address());
            staff.setAddress(normalizedAddress);
        }
        if(changeProfileRequest.dateOfBirth() != null){
            staff.setDateOfBirth(changeProfileRequest.dateOfBirth());
        }
        return staff;
    }
}
