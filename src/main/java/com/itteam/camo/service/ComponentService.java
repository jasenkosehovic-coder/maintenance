package com.itteam.camo.service;

import com.itteam.camo.dto.ComponentRequestDTO;
import com.itteam.camo.dto.ComponentResponseDTO;
import com.itteam.camo.entites.Component;
import com.itteam.camo.entites.Companies;
import com.itteam.camo.entites.Aircraft;
import com.itteam.camo.entites.Part;
import com.itteam.camo.entites.Positions;
import com.itteam.camo.entites.Users;
import com.itteam.camo.exception.BadRequestException;
import com.itteam.camo.exception.NoContentFoundException;
import com.itteam.camo.repositories.AircraftRepository;
import com.itteam.camo.repositories.ComponentRepository;
import com.itteam.camo.repositories.PartRepository;
import com.itteam.camo.repositories.PositionsRepository;
import com.itteam.camo.repositories.UsersRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.apache.commons.lang3.StringUtils.isBlank;

@Slf4j
@Service
public class ComponentService {

    private final ComponentRepository componentRepository;
    private final UsersRepository usersRepository;
    private final AircraftRepository aircraftRepository;
    private final PartRepository partRepository;
    private final PositionsRepository positionsRepository;
    private final AuthenticationService authenticationService;

    public ComponentService(
            ComponentRepository componentRepository,
            UsersRepository usersRepository,
            AircraftRepository aircraftRepository,
            PartRepository partRepository,
            PositionsRepository positionsRepository,
            AuthenticationService authenticationService) {
        this.componentRepository = componentRepository;
        this.usersRepository = usersRepository;
        this.aircraftRepository = aircraftRepository;
        this.partRepository = partRepository;
        this.positionsRepository = positionsRepository;
        this.authenticationService = authenticationService;
    }

    public List<ComponentResponseDTO> findActiveComponentsByUserId(Integer userId) {
        return componentRepository.findByUsers_UserIdAndActiveTrueOrderBySerialNumberAsc(userId)
                .stream()
                .map(this::toComponentResponseDto)
                .toList();
    }

    @Transactional
    public ComponentResponseDTO createComponentForUser(Integer userId, ComponentRequestDTO request) {
        Users user = getUserOrThrow(userId);
        validateRequired(request);
        Component component = new Component();
        applyRequest(component, request, user, true);
        Component saved = componentRepository.save(component);
        return toComponentResponseDto(saved);
    }

    @Transactional
    public ComponentResponseDTO updateComponentForUser(Integer userId, Integer componentId, ComponentRequestDTO request) {
        Component component = getComponentForUserOrThrow(userId, componentId);
        validateRequired(request);
        applyRequest(component, request, component.getUsers(), false);
        Component saved = componentRepository.save(component);
        return toComponentResponseDto(saved);
    }

    @Transactional
    public void deleteComponentForUser(Integer userId, Integer componentId) {
        Component component = getComponentForUserOrThrow(userId, componentId);
        componentRepository.delete(component);
    }

    private void validateRequired(ComponentRequestDTO request) {
        if (request == null) {
            log.error("Component payload is required for: " + request.getSerialNumber());
            throw new BadRequestException("Component payload is required");
        }
        if (isBlank(request.getSerialNumber())) {
            log.error("Serial number is required for: " + request.getName());
            throw new BadRequestException("Serial number is required");
        }
    }

    private void applyRequest(Component component, ComponentRequestDTO request, Users user, boolean isCreate) {
        component.setSerialNumber(request.getSerialNumber());
        component.setMakeName(request.getMakeName());
        component.setModelName(request.getModelName());
        component.setParentPartNumber(request.getParentPartNumber());
        component.setParentSerialNumber(request.getParentSerialNumber());
        component.setManufacturingDate(request.getManufacturingDate());
        component.setName(request.getName());
        component.setTotalCycles(request.getTotalCycles());
        component.setTotalHours(request.getTotalHours());
        component.setInstallCycles(request.getInstallCycles());
        component.setInstallDate(request.getInstallDate());
        component.setInstallHours(request.getInstallHours());
        component.setStatus(request.getStatus());
        component.setMaxCycles(request.getMaxCycles());
        component.setMaxDate(request.getMaxDate());
        component.setMaxHours(request.getMaxHours());
        component.setAta(request.getAta());

        if (request.getAircraftId() != null) {
            component.setAircraft(resolveAircraft(request.getAircraftId()));
        }
        component.setPart(resolvePart(request.getPartId()));
        component.setPositions(resolvePosition(request.getPositionId()));
        component.setActive(request.getActive());
        component.setUsers(user);
        component.setCompanies(resolveCompany(user));

        if (isCreate) {
            component.setSysCreatedBy(user.getUserName());
            component.setActive(true);
        } else {
            component.setSysModifiedBy(user.getUserName());
        }
    }

    private Part resolvePart(Integer partId) {
        if (partId == null) {
            return null;
        }
        return partRepository.findById(partId)
                .orElseThrow(() -> new BadRequestException("Part not found: " + partId));
    }

    private Positions resolvePosition(Integer positionId) {
        if (positionId == null) {
            return null;
        }
        return positionsRepository.findById(positionId)
                .orElseThrow(() -> new BadRequestException("Position not found: " + positionId));
    }

    private Aircraft resolveAircraft(Integer aircraftId) {
        return aircraftRepository.findById(aircraftId)
                .orElseThrow(() -> new BadRequestException("Aircraft not found: " + aircraftId));
    }

    private Companies resolveCompany(Users user) {
        return user != null ? user.getCompanies() : null;
    }

    private Users getUserOrThrow(Integer userId) {
        return usersRepository.findById(userId)
                .orElseThrow(() -> new NoContentFoundException("User not found " + userId));
    }

    private Component getComponentForUserOrThrow(Integer userId, Integer componentId) {
        return componentRepository.findByComponentIdAndUsers_UserId(componentId, userId)
                .orElseThrow(() -> new NoContentFoundException(
                        "Component not found for user " + userId + ", componentId " + componentId));
    }

    private ComponentResponseDTO toComponentResponseDto(Component component) {
        Integer partId = component.getPart() != null ? component.getPart().getPartId() : null;
        Integer positionId = component.getPositions() != null ? component.getPositions().getPositionId() : null;
        return new ComponentResponseDTO(
                component.getComponentId(),
                partId,
                positionId,
                component.getSerialNumber(),
                component.getMakeName(),
                component.getModelName(),
                component.getParentPartNumber(),
                component.getParentSerialNumber(),
                component.getManufacturingDate(),
                component.getName(),
                component.getTotalCycles(),
                component.getTotalHours(),
                component.getInstallCycles(),
                component.getInstallDate(),
                component.getInstallHours(),
                component.getSysCreatedBy(),
                component.getSysModifiedBy(),
                component.getActive(),
                component.getStatus(),
                component.getMaxCycles(),
                component.getMaxDate(),
                component.getMaxHours(),
                component.getAta()
        );
    }
}
