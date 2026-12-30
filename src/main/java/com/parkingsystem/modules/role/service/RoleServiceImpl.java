package com.parkingsystem.modules.role.service;

import com.parkingsystem.common.exception.ResourceDuplicateException;
import com.parkingsystem.common.exception.ResourceNotFoundException;
import com.parkingsystem.common.util.StringUtils;
import com.parkingsystem.modules.role.dto.request.RoleRequest;
import com.parkingsystem.modules.role.dto.request.RoleUpdateRequest;
import com.parkingsystem.modules.role.dto.response.RoleResponse;
import com.parkingsystem.modules.role.entity.Role;
import com.parkingsystem.modules.role.mapper.RoleMapper;
import com.parkingsystem.modules.role.repository.RoleRepository;
import com.parkingsystem.modules.role.specification.RoleSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Locale;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class RoleServiceImpl  implements RoleService {
    private final RoleRepository roleRepository;
    private final RoleMapper roleMapper;
    private final AuditorAware<Long> auditorProvider;

    @Transactional(readOnly = true)
    @Override
    public Page<RoleResponse> getAll(String keyword, Pageable pageable) {
        Specification<Role> spec = RoleSpecification.notDeleted()
                .and(RoleSpecification.hasKeyword(keyword));
        return roleRepository.findAll(spec, pageable)
                .map(roleMapper::toResponse);
    }

    @Transactional(readOnly = true)
    @Override
    public RoleResponse getById(Long id) {
        return roleMapper.toResponse(findNonDeletedRoleOrThrow(id));
    }

    @Transactional
    @Override
    public RoleResponse create(RoleRequest request) {
        String normalizedName = StringUtils.normalizeUpper(request.name());
        if (roleRepository.existsByNameIgnoreCaseAndRemovedAtIsNull(normalizedName)) {
            throw new ResourceDuplicateException("Role already exists with name: " + normalizedName);
        }

        Role role = roleMapper.toEntity(request);
        role.setName(normalizedName);

        return roleMapper.toResponse(roleRepository.save(role));
    }

    @Transactional
    @Override
    public RoleResponse update(Long id, RoleUpdateRequest request) {
        Role role = findNonDeletedRoleOrThrow(id);

        if (request.name() != null) {
            String normalizedName = StringUtils.normalizeUpper(request.name());
            if (roleRepository.existsByNameIgnoreCaseAndIdNotAndRemovedAtIsNull(normalizedName, id)) {
                throw new ResourceDuplicateException("Role already exists with name: " + normalizedName);
            }
            role.setName(normalizedName);
        }

        if (request.description() != null) {
            role.setDescription(StringUtils.trimToNull(request.description()));
        }

        return roleMapper.toResponse(roleRepository.save(role));
    }

    @Transactional
    @Override
    public void delete(Long id) {
        Role role = findNonDeletedRoleOrThrow(id);
        Long currentAccountId = auditorProvider.getCurrentAuditor().orElse(null);
        role.softDelete(currentAccountId);
    }

    //======================================================== HELPER ==================================================

    private Role findNonDeletedRoleOrThrow(Long id) {
        return roleRepository.findByIdAndRemovedAtIsNull(id)
                .orElseThrow(() -> new ResourceNotFoundException("Role not found with id: " + id));
    }
}
