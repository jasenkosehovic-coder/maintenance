package com.itteam.camo.service;

import com.itteam.camo.dto.AircraftOptionDTO;
import com.itteam.camo.dto.AircraftRequestDTO;
import com.itteam.camo.dto.AircraftResponseDTO;
import com.itteam.camo.entites.Aircraft;
import com.itteam.camo.entites.Companies;
import com.itteam.camo.entites.UserAircrafts;
import com.itteam.camo.entites.Users;
import com.itteam.camo.exception.BadRequestException;
import com.itteam.camo.exception.NoContentFoundException;
import com.itteam.camo.repositories.AircraftRepository;
import com.itteam.camo.repositories.CompaniesRepository;
import com.itteam.camo.repositories.UserAircraftsRepository;
import com.itteam.camo.repositories.UsersRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.apache.commons.lang3.StringUtils.isBlank;

@Slf4j
@Service
public class AircraftService {

    private final AircraftRepository aircraftRepository;
    private final UsersRepository usersRepository;
    private final UserAircraftsRepository userAircraftsRepository;
    private final CompaniesRepository companiesRepository;
    private final AuthenticationService authenticationService;

    public AircraftService(
            AircraftRepository aircraftRepository,
            UsersRepository usersRepository,
            UserAircraftsRepository userAircraftsRepository,
            CompaniesRepository companiesRepository,
            AuthenticationService authenticationService) {
        this.aircraftRepository = aircraftRepository;
        this.usersRepository = usersRepository;
        this.userAircraftsRepository = userAircraftsRepository;
        this.companiesRepository = companiesRepository;
        this.authenticationService = authenticationService;
    }

    public List<AircraftOptionDTO> findActiveAircraft() {
        return aircraftRepository
                .findAllByActiveTrueOrderByMakeNameAscModelNameAsc()
                .stream()
                .map(this::toAircraftDtoOption)
                .toList();
    }

    private AircraftOptionDTO toAircraftDtoOption(Aircraft aircraft) {
        String makeName = aircraft.getMakeName() != null ? aircraft.getMakeName() : "";
        String modelName = aircraft.getModelName() != null ? aircraft.getModelName() : "";
        String name = (makeName + " - " + modelName).trim();
        return new AircraftOptionDTO(aircraft.getAircraftId(), name);
    }

    public List<AircraftResponseDTO> findActiveAircraftByUserId(Integer userId) {
        return userAircraftsRepository.findByUsers_UserIdAndActiveTrue(userId)
                .stream()
                .filter(userAircraft -> userAircraft.getAircraft() != null)
                .map(userAircraft -> toAircraftResponseDto(userAircraft.getAircraft(), userAircraft))
                .toList();
    }

    @Transactional
    public AircraftResponseDTO createAircraftForUser(Integer userId, AircraftRequestDTO request) {
        Users user = getUserOrThrow(userId);
        validateRequired(request);
        Aircraft aircraft = new Aircraft();
        applyRequest(aircraft, request, user, true);
        setAuditFields(aircraft, true);
        Aircraft saved = aircraftRepository.save(aircraft);

        UserAircrafts link = new UserAircrafts();
        link.setUsers(user);
        link.setAircraft(saved);
        link.setActive(true);
        boolean makeDefault = Boolean.TRUE.equals(request.getDefaultAircraft());
        if (makeDefault) {
            clearDefaultAircraft(userId, null);
        }
        link.setDefaultAircraft(makeDefault);
        setAuditFields(link, true);
        userAircraftsRepository.save(link);

        return toAircraftResponseDto(saved, link);
    }

    @Transactional
    public AircraftResponseDTO updateAircraftForUser(Integer userId, Integer aircraftId, AircraftRequestDTO request) {
        UserAircrafts userAircraft = getUserAircraftOrThrow(userId, aircraftId);
        validateRequired(request);
        Aircraft aircraft = userAircraft.getAircraft();
        applyRequest(aircraft, request, userAircraft.getUsers(), false);
        setAuditFields(aircraft, false);
        Aircraft saved = aircraftRepository.save(aircraft);
        if (request.getDefaultAircraft() != null) {
            boolean makeDefault = Boolean.TRUE.equals(request.getDefaultAircraft());
            if (makeDefault) {
                clearDefaultAircraft(userId, userAircraft.getUserAircraftId());
            }
            userAircraft.setDefaultAircraft(makeDefault);
            setAuditFields(userAircraft, false);
            userAircraftsRepository.save(userAircraft);
        }
        return toAircraftResponseDto(saved, userAircraft);
    }

    @Transactional
    public void deleteAircraftForUser(Integer userId, Integer aircraftId) {
        UserAircrafts userAircraft = getUserAircraftOrThrow(userId, aircraftId);
        userAircraft.setActive(false);
        setAuditFields(userAircraft, false);
        userAircraftsRepository.save(userAircraft);
    }

    private void validateRequired(AircraftRequestDTO request) {
        if (request == null) {
            throw new BadRequestException("Aircraft payload is required");
        }
        if (isBlank(request.getMakeName())) {
            throw new BadRequestException("Make name is required");
        }
        if (isBlank(request.getModelName())) {
            throw new BadRequestException("Model name is required");
        }
        if (isBlank(request.getRegistration())) {
            throw new BadRequestException("Registration is required");
        }
        if (isBlank(request.getSerial())) {
            throw new BadRequestException("Serial is required");
        }
    }

    private void applyRequest(Aircraft aircraft, AircraftRequestDTO request, Users user, boolean isCreate) {
        aircraft.setMakeName(request.getMakeName());
        aircraft.setModelName(request.getModelName());
        aircraft.setRegistration(request.getRegistration());
        aircraft.setSerial(request.getSerial());
        aircraft.setAircraftStatus(request.getAircraftStatus());
        aircraft.setAmmReference(request.getAmmReference());
        aircraft.setManufactureDate(request.getManufactureDate());
        aircraft.setMpdReference(request.getMpdReference());
        aircraft.setMtowKg(request.getMtowKg());
        aircraft.setTotalCycles(request.getTotalCycles());
        aircraft.setTotalHours(request.getTotalHours());
        aircraft.setInstallDate(request.getInstallDate());
        aircraft.setInstallCycles(request.getInstallCycles());
        aircraft.setInstallHours(request.getInstallHours());
        aircraft.setCautionCycles(request.getCautionCycles());
        aircraft.setCautionHours(request.getCautionHours());
        aircraft.setCautionDate(request.getCautionDate());

        if (isCreate) {
            aircraft.setCompanies(resolveCompany(request.getCompanyId(), user));
        } else if (request.getCompanyId() != null) {
            aircraft.setCompanies(resolveCompany(request.getCompanyId(), null));
        }

        if (request.getActive() != null) {
            aircraft.setActive(request.getActive());
        } else if (isCreate) {
            aircraft.setActive(true);
        }
    }

    private Companies resolveCompany(Integer companyId, Users user) {
        if (companyId != null) {
            return companiesRepository.findById(companyId).orElse(null);
        }
        return user != null ? user.getCompanies() : null;
    }

    private Users getUserOrThrow(Integer userId) {
        return usersRepository.findById(userId)
                .orElseThrow(() -> new NoContentFoundException("User not found " + userId));
    }

    private UserAircrafts getUserAircraftOrThrow(Integer userId, Integer aircraftId) {
        return userAircraftsRepository.findByUsers_UserIdAndAircraft_AircraftId(userId, aircraftId)
                .orElseThrow(() -> new NoContentFoundException(
                        "Aircraft not found for user " + userId + ", aircraftId " + aircraftId));
    }

    private AircraftResponseDTO toAircraftResponseDto(Aircraft aircraft, UserAircrafts userAircrafts) {
        Integer companyId = aircraft.getCompanies() != null ? aircraft.getCompanies().getCompanyId() : null;
        return new AircraftResponseDTO(
                aircraft.getAircraftId(),
                aircraft.getMakeName(),
                aircraft.getModelName(),
                aircraft.getRegistration(),
                aircraft.getSerial(),
                aircraft.getAircraftStatus(),
                aircraft.getAmmReference(),
                aircraft.getManufactureDate(),
                aircraft.getMpdReference(),
                aircraft.getMtowKg(),
                aircraft.getTotalCycles(),
                aircraft.getTotalHours(),
                aircraft.getInstallDate(),
                aircraft.getInstallCycles(),
                aircraft.getInstallHours(),
                aircraft.getCautionCycles(),
                aircraft.getCautionHours(),
                aircraft.getCautionDate(),
                companyId,
                aircraft.isActive(),
                userAircrafts != null ? userAircrafts.isDefaultAircraft() : null
        );
    }

    private void clearDefaultAircraft(Integer userId, Integer excludeUserAircraftId) {
        List<UserAircrafts> links = userAircraftsRepository.findByUsers_UserIdAndActiveTrue(userId);
        List<UserAircrafts> toUpdate = links.stream()
                .filter(link -> excludeUserAircraftId == null
                        || link.getUserAircraftId() == null
                        || !link.getUserAircraftId().equals(excludeUserAircraftId))
                .filter(UserAircrafts::isDefaultAircraft)
                .peek(link -> link.setDefaultAircraft(false))
                .toList();
        if (!toUpdate.isEmpty()) {
            String user = authenticationService.getCurrentUserName();
            toUpdate.forEach(link -> link.setSysModifiedBy(user));
            userAircraftsRepository.saveAll(toUpdate);
        }
    }

    private void setAuditFields(Aircraft aircraft, boolean isCreate) {
        String user = authenticationService.getCurrentUserName();
        if (isCreate) {
            aircraft.setSysCreatedBy(user);
        }
        aircraft.setSysModifiedBy(user);
    }

    private void setAuditFields(UserAircrafts userAircrafts, boolean isCreate) {
        String user = authenticationService.getCurrentUserName();
        if (isCreate) {
            userAircrafts.setSysCreatedBy(user);
        }
        userAircrafts.setSysModifiedBy(user);
    }
}
