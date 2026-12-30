package com.parkingsystem.modules.customer.service;

import com.parkingsystem.common.exception.ResourceDuplicateException;
import com.parkingsystem.common.exception.ResourceNotFoundException;
import com.parkingsystem.common.util.StringUtils;
import com.parkingsystem.modules.account.entity.Account;
import com.parkingsystem.modules.customer.dto.request.CustomerRequest;
import com.parkingsystem.modules.customer.dto.request.CustomerUpdateRequest;
import com.parkingsystem.modules.customer.dto.response.CustomerResponse;
import com.parkingsystem.modules.customer.entity.Customer;
import com.parkingsystem.modules.customer.mapper.CustomerMapper;
import com.parkingsystem.modules.customer.repository.CustomerRepository;
import com.parkingsystem.modules.customer.specification.CustomerSpecification;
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
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerMapper customerMapper;
    private final AuditorAware<Long> auditorProvider;

    @Override
    @Transactional(readOnly = true)
    public Page<CustomerResponse> getAll(String keyword, Pageable pageable) {
        Specification<Customer> spec = CustomerSpecification.notDeleted()
                .and(CustomerSpecification.hasKeyword(keyword));
        return customerRepository.findAll(spec, pageable)
                .map(customerMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public CustomerResponse getById(Long id) {
        return customerMapper.toResponse(findNonDeletedCustomerOrThrow(id));
    }

    @Override
    @Transactional(readOnly = true)
    public CustomerResponse getMyProfile() {
        Long accountId = getCurrentUserDetails().getId();
        return customerMapper.toResponse(findNonDeletedCustomerByAccountIdOrThrow(accountId));
    }


    @Override
    @Transactional
    public CustomerResponse create(CustomerRequest request, Account account) {
        String normalizedEmail = StringUtils.normalizeLower(request.email());
        String normalizedName = StringUtils.normalizeFullName(request.name());
        if (customerRepository.existsByEmailAndRemovedAtIsNull(normalizedEmail)) {
            throw new ResourceDuplicateException("Email already exists");
        }
        if (request.phone() != null && customerRepository.existsByPhoneAndRemovedAtIsNull(request.phone())) {
            throw new ResourceDuplicateException("Phone already exists");
        }

        Customer customer = new Customer();

        customer.setAccount(account);
        customer.setEmail(normalizedEmail);
        customer.setName(normalizedName);
        customer.setPhone(request.phone());
        return customerMapper.toResponse(customerRepository.save(customer));
    }

    @Override
    @Transactional
    public CustomerResponse update(Long id, CustomerUpdateRequest request) {
        Customer customer = findNonDeletedCustomerOrThrow(id);
        return applyUpdate(customer, request);
    }

    @Override
    @Transactional
    public CustomerResponse changeProfile(CustomerUpdateRequest request) {
        Long accountId = getCurrentUserDetails().getId();
        Customer customer = findNonDeletedCustomerByAccountIdOrThrow(accountId);
        return applyUpdate(customer, request);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Customer customer = findNonDeletedCustomerOrThrow(id);
        Long currentAccountId = auditorProvider.getCurrentAuditor().orElse(null);
        customer.softDelete(currentAccountId);
    }

    //======================================================== HELPER ==================================================
    private CustomerResponse applyUpdate(Customer customer, CustomerUpdateRequest request) {
        if (request.name() != null) {
            customer.setName(StringUtils.normalizeFullName(request.name()));
        }
        if (request.email() != null) {
            String normalizedEmail = StringUtils.normalizeLower(request.email());
            if (!normalizedEmail.equals(customer.getEmail())
                    && customerRepository.existsByEmailAndIdNotAndRemovedAtIsNull(normalizedEmail, customer.getId())) {
                throw new ResourceDuplicateException("Email already exists");
            }
            customer.setEmail(normalizedEmail);
        }
        if (request.phone() != null) {
            String normalizedPhone = StringUtils.trimToNull(request.phone());
            if (normalizedPhone != null
                    && !Objects.equals(normalizedPhone, customer.getPhone())
                    && customerRepository.existsByPhoneAndIdNotAndRemovedAtIsNull(normalizedPhone, customer.getId())) {
                throw new ResourceDuplicateException("Phone already exists");
            }
            customer.setPhone(normalizedPhone);
        }
        return customerMapper.toResponse(customerRepository.save(customer));
    }

    private Customer findNonDeletedCustomerOrThrow(Long id) {
        return customerRepository.findByIdAndRemovedAtIsNull(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id " + id));
    }

    private Customer findNonDeletedCustomerByAccountIdOrThrow(Long accountId) {
        return customerRepository.findByAccountIdAndRemovedAtIsNull(accountId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with account id " + accountId));
    }
}
