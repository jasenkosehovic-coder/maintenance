package com.itteam.camo.service;

import com.itteam.camo.dto.PositionOptionDTO;
import com.itteam.camo.dto.PositionRequestDTO;
import com.itteam.camo.dto.PositionResponseDTO;
import com.itteam.camo.entities.Positions;
import com.itteam.camo.exception.BadRequestException;
import com.itteam.camo.exception.NoContentFoundException;
import com.itteam.camo.repositories.PositionsRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.apache.commons.lang3.StringUtils.isBlank;

@Slf4j
@Service
public class PositionService {

  private final PositionsRepository positionsRepository;
  private final AuthenticationService authenticationService;

  public PositionService(PositionsRepository positionsRepository, AuthenticationService authenticationService) {
    this.positionsRepository = positionsRepository;
    this.authenticationService = authenticationService;
  }

  public List<PositionResponseDTO> findPositions(Integer aircraftId) {
    return getPositions(aircraftId)
        .stream()
        .map(this::toResponse)
        .toList();
  }

  public List<PositionOptionDTO> findPositionOptions(Integer aircraftId) {
    return getActivePositions(aircraftId)
        .stream()
        .map(position -> new PositionOptionDTO(position.getPositionId(), position.getName(), position.getAircraftId()))
        .toList();
  }

  @Transactional
  public PositionResponseDTO createPosition(PositionRequestDTO request) {
    validateRequired(request);
    Positions position = new Positions();
    applyRequest(position, request, true);
    Positions saved = positionsRepository.save(position);
    return toResponse(saved);
  }

  @Transactional
  public PositionResponseDTO updatePosition(Integer positionId, PositionRequestDTO request) {
    validateRequired(request);
    Positions position = positionsRepository.findById(positionId)
        .orElseThrow(() -> new NoContentFoundException("Position not found " + positionId));
    applyRequest(position, request, false);
    Positions saved = positionsRepository.save(position);
    return toResponse(saved);
  }

  @Transactional
  public void deletePosition(Integer positionId) {
    Positions position = positionsRepository.findById(positionId)
        .orElseThrow(() -> new NoContentFoundException("Position not found " + positionId));
    positionsRepository.delete(position);
  }

  private List<Positions> getPositions(Integer aircraftId) {
    if (aircraftId != null) {
      return positionsRepository.findByAircraftIdOrAircraftIdIsNullOrderByNameAsc(aircraftId);
    } else
      throw new NoContentFoundException("Aircraft not found " + aircraftId);
  }

  private List<Positions> getActivePositions(Integer aircraftId) {
    if (aircraftId != null) {
      return positionsRepository.findByAircraftIdOrAircraftIdIsNullAndActiveTrueOrderByNameAsc(aircraftId);
    } else
      throw new NoContentFoundException("Aircraft not found " + aircraftId);
  }

  private void validateRequired(PositionRequestDTO request) {
    if (request == null) {
      throw new BadRequestException("Position payload is required");
    }
    if (isBlank(request.getName())) {
      throw new BadRequestException("Position name is required");
    }
  }

  private void applyRequest(Positions position, PositionRequestDTO request, boolean isCreate) {
    position.setName(request.getName());
    position.setDescription(request.getDescription());
    position.setAta(request.getAta());
    position.setAircraftId(request.getAircraftId());
    position.setActive(request.getActive());
    String userName = authenticationService.getCurrentUserName();
    if (isCreate) {
      position.setSysCreatedBy(userName);
      position.setActive(request.getActive() == null || request.getActive());
    } else {
      position.setSysModifiedBy(userName);
    }
  }

  private PositionResponseDTO toResponse(Positions position) {
    return new PositionResponseDTO(
        position.getPositionId(),
        position.getName(),
        position.getDescription(),
        position.getAta(),
        position.getAircraftId(),
        position.getSysCreatedDate(),
        position.isActive()
    );
  }
}
