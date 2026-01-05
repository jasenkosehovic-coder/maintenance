package com.itteam.camo.service;

import com.itteam.camo.dto.UserRequestDTO;
import com.itteam.camo.dto.UserResponseDTO;
import com.itteam.camo.entites.Companies;
import com.itteam.camo.entites.Roles;
import com.itteam.camo.entites.UserRoles;
import com.itteam.camo.entites.Users;
import com.itteam.camo.exception.BadRequestException;
import com.itteam.camo.exception.BusinessRuleException;
import com.itteam.camo.exception.NoContentFoundException;
import com.itteam.camo.repositories.CompaniesRepository;
import com.itteam.camo.repositories.RolesRepository;
import com.itteam.camo.repositories.UserAircraftsRepository;
import com.itteam.camo.repositories.UserRolesRepository;
import com.itteam.camo.repositories.UsersRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import static org.apache.commons.lang3.StringUtils.isBlank;

@Slf4j
@Service
public class UsersService {

    private final UsersRepository usersRepository;
    private final CompaniesRepository companiesRepository;
    private final RolesRepository rolesRepository;
    private final UserRolesRepository userRolesRepository;
    private final UserAircraftsRepository userAircraftsRepository;
    private final AuthenticationService authenticationService;

    public UsersService(
            UsersRepository usersRepository,
            CompaniesRepository companiesRepository,
            RolesRepository rolesRepository,
            UserRolesRepository userRolesRepository,
            UserAircraftsRepository userAircraftsRepository,
            AuthenticationService authenticationService) {
        this.usersRepository = usersRepository;
        this.companiesRepository = companiesRepository;
        this.rolesRepository = rolesRepository;
        this.userRolesRepository = userRolesRepository;
        this.userAircraftsRepository = userAircraftsRepository;
        this.authenticationService = authenticationService;
    }

    public List<UserResponseDTO> getUsers() {
        return usersRepository.findAllWithRelations()
                .stream()
                .map(this::toResponseUserDto)
                .toList();
    }

    @Transactional
    public Users createUser(UserRequestDTO request) {
        if (request.getUserName() == null || request.getUserName().isBlank()) {
            throw new BadRequestException("User name is required");
        }
        if (usersRepository.findByUserName(request.getUserName()).isPresent()) {
            throw new BusinessRuleException(String.format("User name already exists %s", request.getUserName()));
        }
        Users user = new Users();
        applyRequestToUser(user, request, true);
        Users saved = usersRepository.save(user);
        updateUserRoles(saved, request.getRoleIds());
        return saved;
    }

    @Transactional
    public Users updateUser(String userName, UserRequestDTO request) {
        Optional<Users> existing = usersRepository.findByUserName(userName);
        if (existing.isEmpty()) {
            throw new NoContentFoundException("User not found " + userName);
        }

        Users user = existing.get();
        applyRequestToUser(user, request, false);
        Users saved = usersRepository.save(user);
        updateUserRoles(saved, request.getRoleIds());
        return saved;
    }

    @Transactional
    public void deleteUser(String userName) {
        String currentUser = authenticationService.getCurrentUserName();
        if (currentUser != null && currentUser.equalsIgnoreCase(userName)) {
            throw new BusinessRuleException("Current user cannot delete himself");
        }

        Optional<Users> existing = usersRepository.findByUserName(userName);
        if (existing.isEmpty()) {
            throw new NoContentFoundException("User not found " + userName);
        }

        Users user = existing.get();
        userRolesRepository.deleteByUsers(user);
        userAircraftsRepository.deleteByUsers(user);
        usersRepository.delete(user);
    }

    @Transactional
    public void deleteUsers(List<String> userNames) {
        if (userNames == null || userNames.isEmpty()) {
            throw new BadRequestException("User names list is required");
        }

        String currentUser = authenticationService.getCurrentUserName();
        if (currentUser != null && userNames.stream().anyMatch(name -> name != null && name.equalsIgnoreCase(currentUser))) {
            throw new BusinessRuleException("Current user cannot delete himself");
        }

        List<Users> users = usersRepository.findAllByUserNameIn(userNames);
        users.forEach(user -> {
            userRolesRepository.deleteByUsers(user);
            userAircraftsRepository.deleteByUsers(user);
        });
        usersRepository.deleteAll(users);
    }

    public UserResponseDTO toResponseUserDto(Users user) {
        Integer companyId = user.getCompanies() != null ? user.getCompanies().getCompanyId() : null;
        LocalDate licenceDate = user.getLicenceActiveUntil() != null
                ? user.getLicenceActiveUntil()
                : null;

        List<Integer> roleIds = user.getUserRoleses() != null
                ? user.getUserRoleses().stream()
                .filter(UserRoles::getActive)
                .map(ur -> ur.getRoles() != null ? ur.getRoles().getRoleId() : null)
                .filter(Objects::nonNull)
                .toList()
                : Collections.emptyList();

        return new UserResponseDTO(
                user.getUserName(),
                user.getFirstName(),
                user.getLastName(),
                companyId,
                user.getOib(),
                user.getMail(),
                roleIds,
                licenceDate,
                user.getActive()
        );
    }

    private void applyRequestToUser(Users user, UserRequestDTO request, boolean isCreate) {
        if (isCreate) {
            user.setUserName(request.getUserName());
            user.setSysCreatedBy(request.getUserName());
        } else
            user.setSysModifiedBy(request.getUserName());
        if (isBlank(request.getPassword()) && isCreate) {
            log.error("Password is required for create user: " + request.getUserName());
            throw new BadRequestException("Password is required");
        }
        if (!isBlank(request.getPassword())) {
            user.setPassword(request.getPassword());
        }
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setOib(request.getOib());
        user.setMail(request.getMail());

        if (request.getActive() != null) {
            user.setActive(request.getActive());
        } else if (isCreate) {
            user.setActive(true);
        }

        if (request.getLicenceDate() != null) {
            user.setLicenceActiveUntil(request.getLicenceDate());
        } else {
            user.setLicenceActiveUntil(null);
        }

        Companies companies = resolveCompany(request.getCompanyId());
        user.setCompanies(companies);
    }

    private Companies resolveCompany(Integer companyId) {
        if (companyId == null) {
            return null;
        }
        return companiesRepository.findById(companyId).orElse(null);
    }

    private void updateUserRoles(Users user, List<Integer> roleIds) {
        userRolesRepository.deleteByUsers(user);
        if (roleIds == null || roleIds.isEmpty()) {
            return;
        }

        List<UserRoles> roles = roleIds.stream()
                .filter(Objects::nonNull)
                .distinct()
                .map(roleId -> {
                    Roles role = rolesRepository.getReferenceById(roleId);
                    UserRoles userRole = new UserRoles();
                    userRole.setUsers(user);
                    userRole.setRoles(role);
                    userRole.setActive(true);
                    userRole.setSysCreatedBy(user.getSysCreatedBy());
                    userRole.setSysModifiedBy(user.getSysModifiedBy());
                    return userRole;
                })
                .toList();
        userRolesRepository.saveAll(roles);
    }

}
