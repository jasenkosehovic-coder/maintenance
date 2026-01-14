package com.itteam.camo.service;

import com.itteam.camo.dto.PartOptionDTO;
import com.itteam.camo.dto.PartRequestDTO;
import com.itteam.camo.dto.PartResponseDTO;
import com.itteam.camo.entites.Part;
import com.itteam.camo.exception.BadRequestException;
import com.itteam.camo.exception.NoContentFoundException;
import com.itteam.camo.repositories.PartRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.apache.commons.lang3.StringUtils.isBlank;

@Slf4j
@Service
public class PartService {

  private final PartRepository partRepository;
  private final AuthenticationService authenticationService;

  public PartService(PartRepository partRepository, AuthenticationService authenticationService) {
    this.partRepository = partRepository;
    this.authenticationService = authenticationService;
  }

  public List<PartResponseDTO> findParts(Integer aircraftId) {
    return getParts(aircraftId)
        .stream()
        .map(this::toResponse)
        .toList();
  }

  public List<PartOptionDTO> findPartOptions(Integer aircraftId) {
    return getActiveParts(aircraftId)
        .stream()
        .map(part -> new PartOptionDTO(part.getPartId(), part.getName(), part.getAircraftId()))
        .toList();
  }

  @Transactional
  public PartResponseDTO createPart(PartRequestDTO request) {
    validateRequired(request);
    Part part = new Part();
    applyRequest(part, request, true);
    Part saved = partRepository.save(part);
    return toResponse(saved);
  }

  @Transactional
  public PartResponseDTO updatePart(Integer partId, PartRequestDTO request) {
    validateRequired(request);
    Part part = partRepository.findById(partId)
        .orElseThrow(() -> new NoContentFoundException("Part not found " + partId));
    applyRequest(part, request, false);
    Part saved = partRepository.save(part);
    return toResponse(saved);
  }

  @Transactional
  public void deletePart(Integer partId) {
    Part part = partRepository.findById(partId)
        .orElseThrow(() -> new NoContentFoundException("Part not found " + partId));
    partRepository.delete(part);
  }

  private List<Part> getParts(Integer aircraftId) {
    if (aircraftId != null) {
      return partRepository.findByAircraftIdOrAircraftIdIsNullOrderByNameAsc(aircraftId);
    }
    else
      throw new NoContentFoundException("Aircraft not found " + aircraftId);
  }

  private List<Part> getActiveParts(Integer aircraftId) {
    if (aircraftId != null) {
      return partRepository.findByAircraftIdOrAircraftIdIsNullAndActiveTrueOrderByNameAsc(aircraftId);
    }
    else
      throw new NoContentFoundException("Aircraft not found " + aircraftId);
  }

  private void validateRequired(PartRequestDTO request) {
    if (request == null) {
      throw new BadRequestException("Part payload is required");
    }
    if (isBlank(request.getName())) {
      throw new BadRequestException("Part name is required");
    }
  }

  private void applyRequest(Part part, PartRequestDTO request, boolean isCreate) {
    part.setName(request.getName());
    part.setDescription(request.getDescription());
    part.setMakeName(request.getMakeName());
    part.setModelName(request.getModelName());
    part.setAircraftId(request.getAircraftId());
    part.setActive(request.getActive());
    String userName = authenticationService.getCurrentUserName();
    if (isCreate) {
      part.setSysCreatedBy(userName);
      part.setActive(request.getActive() == null || request.getActive());
    } else {
      part.setSysModifiedBy(userName);
    }
  }

  private PartResponseDTO toResponse(Part part) {
    return new PartResponseDTO(
        part.getPartId(),
        part.getName(),
        part.getDescription(),
        part.getMakeName(),
        part.getModelName(),
        part.getAircraftId(),
        part.getSysCreatedDate(),
        part.isActive()
    );
  }
}
