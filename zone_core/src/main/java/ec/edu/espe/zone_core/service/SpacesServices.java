package ec.edu.espe.zone_core.service;

import java.util.List;
import java.util.UUID;

import ec.edu.espe.zone_core.dto.SpaceRequestDto;
import ec.edu.espe.zone_core.dto.SpaceResponseDto;

public interface SpacesServices {

    SpaceResponseDto createSpace(SpaceRequestDto dto);
    SpaceResponseDto updateSpace(UUID id, SpaceRequestDto dto);
    String deleteSpace(UUID id);
    List<SpaceResponseDto> getAllSpaces();
    SpaceResponseDto getSpaceById(UUID id);
    List<SpaceResponseDto> getSpacesByZone(UUID zoneId);
    List<SpaceResponseDto> getAvailableSpaces();
    SpaceResponseDto getSpaceByCode(String code);
    SpaceResponseDto updateSpaceStatus(UUID id, String status);
    
}
