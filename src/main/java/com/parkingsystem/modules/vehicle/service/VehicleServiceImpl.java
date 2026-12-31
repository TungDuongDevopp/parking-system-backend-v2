package com.parkingsystem.modules.vehicle.service;

import com.parkingsystem.common.exception.InvalidRequestException;
import com.parkingsystem.common.exception.ResourceDuplicateException;
import com.parkingsystem.common.exception.ResourceNotFoundException;
import com.parkingsystem.common.exception.ResourceOwnershipException;
import com.parkingsystem.common.util.PlateUtils;
import com.parkingsystem.common.util.StringUtils;
import com.parkingsystem.modules.customer.entity.Customer;
import com.parkingsystem.modules.customer.repository.CustomerRepository;
import com.parkingsystem.modules.vehicle.dto.request.VehicleFilterRequest;
import com.parkingsystem.modules.vehicle.dto.request.VehicleRequest;
import com.parkingsystem.modules.vehicle.dto.request.VehicleUpdateAppearanceRequest;
import com.parkingsystem.modules.vehicle.dto.request.VehicleUpdateConfigRequest;
import com.parkingsystem.modules.vehicle.dto.response.MyVehicleResponse;
import com.parkingsystem.modules.vehicle.dto.response.VehicleResponse;
import com.parkingsystem.modules.vehicle.entity.Vehicle;
import com.parkingsystem.modules.vehicle.entity.enumerate.VehicleType;
import com.parkingsystem.modules.vehicle.mapper.VehicleMapper;
import com.parkingsystem.modules.vehicle.repository.VehicleRepository;
import com.parkingsystem.modules.vehicle.specification.VehicleSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import static com.parkingsystem.common.util.UserDetailUtil.getCurrentUserDetails;

@Service
@RequiredArgsConstructor
public class VehicleServiceImpl implements VehicleService{
    private final VehicleRepository vehicleRepository;
    private final VehicleMapper vehicleMapper;
    private final CustomerRepository customerRepository;
    @Override
    @Transactional(readOnly = true)
    public Page<VehicleResponse> getAll(Pageable pageable, VehicleFilterRequest request) {
        Specification<Vehicle> spec = VehicleSpecification.notDeleted();
        if(request != null) {
            if(request.customerId()!=null) {
                existNonDeletedCustomerByIdOrThrow(request.customerId());
            }
            spec = spec.and(buildCommonFilterSpec(request.keyword(),request.customerId(),request.vehicleType()));
        }
        return vehicleRepository.findAll(spec, pageable).map(vehicleMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public VehicleResponse getById(Long id) {
        return vehicleMapper.toResponse(findNonDeletedVehicleByIdOrThrow(id));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<MyVehicleResponse> getAllMyVehicles(Pageable pageable, String keyword, VehicleType vehicleType) {
        Long accountId = getCurrentUserDetails().getId();
        Long customerId = findCustomerIdByAccountIdOrThrow(accountId);
        Specification<Vehicle> spec = VehicleSpecification.notDeleted()
                .and(VehicleSpecification.hasKeyword(keyword))
                .and(VehicleSpecification.hasVehicleType(vehicleType))
                .and(VehicleSpecification.hasCustomerId(customerId));
        return vehicleRepository.findAll(spec, pageable).map(vehicleMapper::toMyVehicle);
    }

    @Override
    @Transactional(readOnly = true)
    public MyVehicleResponse getMyVehicleById(Long id) {
        Long accountId = getCurrentUserDetails().getId();
        Long customerId = findCustomerIdByAccountIdOrThrow(accountId);
        Vehicle vehicle = findNonDeletedVehicleByIdAndCustomerIdOrThrow(id,customerId);
        return vehicleMapper.toMyVehicle(vehicle);
    }

    @Override
    @Transactional
    public MyVehicleResponse create(VehicleRequest request) {
        Long accountId = getCurrentUserDetails().getId();
        Customer customer = customerRepository.findByAccountIdAndRemovedAtIsNull(accountId).orElseThrow(()->new ResourceNotFoundException("Customer not found with accountId: "+ accountId));
        VehicleType vehicleType = request.vehicleType();
        Vehicle vehicle = vehicleMapper.toEntity(request);
        vehicle.setCustomer(customer);
        if(vehicleType.requiresPlate()){
            if(request.licensePlate() == null ){
                throw new InvalidRequestException("License plates are mandatory for this type of vehicle: "+ vehicleType);
            }
            PlateUtils.validate(request.licensePlate(), vehicleType);
            if(vehicleRepository.existsByLicensePlateAndRemovedAtIsNull(request.licensePlate())){
                throw new ResourceDuplicateException("Plate already exists!");
            }
            vehicle.setLicensePlate(request.licensePlate());
        }
        else{
            String plate = generatePlate(vehicleType);

           vehicle.setLicensePlate(plate);
        }

        String normalizeColor = StringUtils.normalizeUpper(request.color());
        vehicle.setColor(normalizeColor);
        return vehicleMapper.toMyVehicle(vehicleRepository.save(vehicle));
    }

    @Override
    @Transactional
    public MyVehicleResponse updateAppearance(Long id, VehicleUpdateAppearanceRequest request) {
        Long accountId = getCurrentUserDetails().getId();
        Long customerId = findCustomerIdByAccountIdOrThrow(accountId);
        Vehicle existVehicle = findNonDeletedVehicleByIdAndCustomerIdOrThrow(id,customerId);
        if(request.color()!=null) {
            String normalizeColor = StringUtils.normalizeUpper(request.color());
            existVehicle.setColor(normalizeColor);
        }
        if(request.brand()!=null) {
            String normalizeBrand = StringUtils.trimToNull(request.brand());
            existVehicle.setBrand(normalizeBrand);
        }
        if(request.description()!=null) {
            String normalizeDescription = StringUtils.trimToNull(request.description());
            existVehicle.setDescription(normalizeDescription);
        }
        return vehicleMapper.toMyVehicle(vehicleRepository.save(existVehicle));
    }

    @Override
    @Transactional
    public MyVehicleResponse updateConfig(Long id, VehicleUpdateConfigRequest request) {
        Long accountId = getCurrentUserDetails().getId();
        Long customerId = findCustomerIdByAccountIdOrThrow(accountId);
        Vehicle existVehicle = findNonDeletedVehicleByIdAndCustomerIdOrThrow(id, customerId);

        VehicleType currentType = existVehicle.getVehicleType();
        VehicleType targetType = request.vehicleType() != null ? request.vehicleType() : currentType;
        boolean hasChangeType = targetType != currentType;

        if (targetType.requiresPlate()) {
            if (request.licensePlate() != null) {
                PlateUtils.validate(request.licensePlate(), targetType);
                if (!request.licensePlate().equals(existVehicle.getLicensePlate())
                        && vehicleRepository.existsByLicensePlateAndIdNotAndRemovedAtIsNull(request.licensePlate(), existVehicle.getId())) {
                    throw new ResourceDuplicateException("Plate already exists!");
                }
                existVehicle.setLicensePlate(request.licensePlate());
            }
            else {
                if (!currentType.requiresPlate()) {
                    throw new InvalidRequestException("License plates are mandatory for this type of vehicle: " + targetType);
                }
                if (hasChangeType) {
                    PlateUtils.validate(existVehicle.getLicensePlate(), targetType);
                }
            }
        } else {
            if (request.licensePlate() != null) {
                throw new InvalidRequestException("License plates cannot be created manually");
            }
            if (hasChangeType) {
                existVehicle.setLicensePlate(generatePlate(targetType));
            }
        }

        existVehicle.setVehicleType(targetType);
        return vehicleMapper.toMyVehicle(vehicleRepository.save(existVehicle));
    }


    @Override
    @Transactional
    public void delete(Long id) {
        Long accountId = getCurrentUserDetails().getId();
        Long customerId = findCustomerIdByAccountIdOrThrow(accountId);
        Vehicle vehicle = findNonDeletedVehicleByIdAndCustomerIdOrThrow(id,customerId);
        vehicle.softDelete(accountId);
    }

    //======================================================== HELPER ==================================================

    private Vehicle findNonDeletedVehicleByIdOrThrow(Long id){
        return vehicleRepository.findByIdAndRemovedAtIsNull(id).orElseThrow(()->new ResourceNotFoundException("Vehicle not found with id: "+id));
    }

    private String generatePlate(VehicleType vehicleType) {
        String plate;
        do{
            plate = PlateUtils.generatePlateNumber(vehicleType);
        } while(vehicleRepository.existsByLicensePlateAndRemovedAtIsNull(plate));
        return plate;
    }

    private Long findCustomerIdByAccountIdOrThrow(Long accountId){
        Customer customer = customerRepository.findByAccountIdAndRemovedAtIsNull(accountId).orElseThrow(()->new ResourceNotFoundException("Customer not found with accountId: "+accountId));
        return customer.getId();
    }
    private void existNonDeletedCustomerByIdOrThrow(Long id){
        if(!customerRepository.existsByIdAndRemovedAtIsNull(id)) {
            throw new ResourceNotFoundException("Customer not found with id: "+id);
        }
    }
    private Vehicle findNonDeletedVehicleByIdAndCustomerIdOrThrow(Long id,Long customerId){
        Vehicle vehicle = findNonDeletedVehicleByIdOrThrow(id);
        if(!vehicle.getCustomer().getId().equals(customerId)){
            throw new ResourceOwnershipException("You are not owner the of this vehicle");
        }
        return vehicle;
    }
    private Specification<Vehicle> buildCommonFilterSpec(String keyword, Long customerId, VehicleType vehicleType) {
        return VehicleSpecification.hasKeyword(keyword)
                .and(VehicleSpecification.hasVehicleType(vehicleType))
                .and(VehicleSpecification.hasCustomerId(customerId));

    }




}
