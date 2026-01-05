package com.itteam.camo.service;

import com.itteam.camo.dto.AircraftOptionDTO;
import com.itteam.camo.entites.Aircraft;
import com.itteam.camo.repositories.AircraftRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class AircraftService {

    private final AircraftRepository aircraftRepository;

    public AircraftService(AircraftRepository aircraftRepository) {
        this.aircraftRepository = aircraftRepository;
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
}
