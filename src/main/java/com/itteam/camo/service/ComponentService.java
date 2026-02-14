package com.itteam.camo.service;

import com.itteam.camo.dto.ComponentRequestDTO;
import com.itteam.camo.dto.ComponentResponseDTO;
import com.itteam.camo.entities.Component;
import com.itteam.camo.entities.Companies;
import com.itteam.camo.entities.Aircraft;
import com.itteam.camo.entities.Positions;
import com.itteam.camo.entities.Users;
import com.itteam.camo.exception.BadRequestException;
import com.itteam.camo.exception.NoContentFoundException;
import com.itteam.camo.repositories.AircraftRepository;
import com.itteam.camo.repositories.ComponentRepository;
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
    private final PositionsRepository positionsRepository;
    private final AuthenticationService authenticationService;

    public ComponentService(
            ComponentRepository componentRepository,
            UsersRepository usersRepository,
            AircraftRepository aircraftRepository,
            PositionsRepository positionsRepository,
            AuthenticationService authenticationService) {
        this.componentRepository = componentRepository;
        this.usersRepository = usersRepository;
        this.aircraftRepository = aircraftRepository;
        this.positionsRepository = positionsRepository;
        this.authenticationService = authenticationService;
    }

    public List<ComponentResponseDTO> findActiveComponentsByUserId(Integer userId) {
        return componentRepository.findByUsers_UserIdOrderBySerialNumberAsc(userId)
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
    public ComponentResponseDTO updateComponentForUser(Integer userId, Integer componentId,
            ComponentRequestDTO request) {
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
        if (isBlank(request.getPartNumber())) {
            log.error("Part number is required for: " + request.getName());
            throw new BadRequestException("Part number is required");
        }
    }

    private void applyRequest(Component component, ComponentRequestDTO request, Users user, boolean isCreate) {
        component.setPartNumber(request.getPartNumber());
        component.setSerialNumber(request.getSerialNumber());
        component.setMakeName(request.getMakeName());
        component.setModelName(request.getModelName());
        component.setName(request.getName());
        component.setParentPartNumber(request.getParentPartNumber());
        component.setParentSerialNumber(request.getParentSerialNumber());
        component.setManufacturingDate(request.getManufacturingDate());
        component.setGroup(request.getGroup());
        component.setInstallDate(request.getInstallDate());
        component.setInstallCycles(request.getInstallCycles());
        component.setInstallHours(request.getInstallHours());
        component.setCsn(request.getCsn());
        component.setTsn(request.getTsn());
        component.setCsi(request.getCsi());
        component.setTsi(request.getTsi());
        component.setCso(request.getCso());
        component.setTso(request.getTso());
        component.setStatus(request.getStatus());
        component.setLimitCycles(request.getLimitCycles());
        component.setLimitDate(request.getLimitDate());
        component.setLimitHours(request.getLimitHours());
        component.setAta(request.getAta());
        component.setReplaceComponentSerial(request.getReplaceComponentSerial());

        if (request.getAircraftId() != null) {
            component.setAircraft(resolveAircraft(request.getAircraftId()));
        }
        component.setPositions(resolvePosition(request.getPositionId()));
        component.setActive(request.getActive());
        component.setUsers(user);
        component.setCompanies(resolveCompany(user));

        if (isCreate) {
            component.setSysCreatedBy(user.getUserName());
        } else {
            component.setSysModifiedBy(user.getUserName());
        }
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
        Integer positionId = component.getPositions() != null ? component.getPositions().getPositionId() : null;
        return new ComponentResponseDTO(
                component.getComponentId(),
                positionId,
                component.getPartNumber(),
                component.getSerialNumber(),
                component.getMakeName(),
                component.getModelName(),
                component.getParentPartNumber(),
                component.getParentSerialNumber(),
                component.getManufacturingDate(),
                component.getName(),
                component.getCsn(),
                component.getTsn(),
                component.getCsi(),
                component.getTsi(),
                component.getCso(),
                component.getTso(),
                component.getInstallCycles(),
                component.getInstallDate(),
                component.getInstallHours(),
                component.getSysCreatedBy(),
                component.getSysModifiedBy(),
                component.getActive(),
                component.getStatus(),
                component.getLimitCycles(),
                component.getLimitDate(),
                component.getLimitHours(),
                component.getAta(),
                component.getReplaceComponentSerial(),
                component.getGroup());
    }
}
