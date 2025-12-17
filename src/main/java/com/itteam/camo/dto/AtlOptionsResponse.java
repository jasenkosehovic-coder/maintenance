package com.itteam.camo.dto;

import java.util.Collections;
import java.util.List;

public record AtlOptionsResponse(
        String lastAtlNumber,
        List<AirportOption> airports,
        List<FlightTypeOption> flightTypes,
        List<EngineOption> engines,
        List<AtaChapterOption> ataChapters,
        List<ComponentOption> components
) {

    public static AtlOptionsResponse empty() {
        return new AtlOptionsResponse(
                "",
                Collections.emptyList(),
                Collections.emptyList(),
                Collections.emptyList(),
                Collections.emptyList(),
                Collections.emptyList()
        );
    }

    public record AirportOption(String code, String name) {
    }

    public record FlightTypeOption(String code, String name) {
    }

    public record EngineOption(String id, String name) {
    }

    public record AtaChapterOption(String code, String name) {
    }

    public record ComponentOption(String id, String name) {
    }
}