package ec.edu.espe.zone_core.service.impl;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ec.edu.espe.zone_core.dto.SpaceRequestDto;
import ec.edu.espe.zone_core.dto.SpaceResponseDto;
import ec.edu.espe.zone_core.model.Spaces;
import ec.edu.espe.zone_core.model.SpacesStatus;
import ec.edu.espe.zone_core.model.Zone;
import ec.edu.espe.zone_core.repository.SpacesRepository;
import ec.edu.espe.zone_core.repository.ZoneRepository;
import ec.edu.espe.zone_core.service.SpacesServices;
import ec.edu.espe.zone_core.messaging.NotificationEventPublisher;

@Service
@Transactional
public class SpacesServiceImpl implements SpacesServices {

    @Autowired
    private SpacesRepository spacesRepository;

    @Autowired
    private ZoneRepository zoneRepository;

    @Autowired
    private NotificationEventPublisher notificationEventPublisher;

    @Override
    public SpaceResponseDto createSpace(SpaceRequestDto dto) {
        Zone zone = zoneRepository.findById(dto.getZoneId())
                .orElseThrow(() -> new RuntimeException("Zone not found with id: " + dto.getZoneId()));

        Spaces space = new Spaces();
        space.setCode(dto.getCode());
        space.setStatus(dto.getStatus());
        space.setIsReserved(dto.getIsReserved());
        space.setPriority(dto.getPriority());
        space.setZone(zone);

        Spaces savedSpace = spacesRepository.save(space);
        
        notificationEventPublisher.publishSpaceCreatedEvent(
            savedSpace.getId().toString(),
            savedSpace.getCode(),
            zone.getId().toString()
        );
        
        return mapToResponseDto(savedSpace);
    }

    @Override
    public SpaceResponseDto updateSpace(UUID id, SpaceRequestDto dto) {
        Spaces space = spacesRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Space not found with id: " + id));

        Zone zone = zoneRepository.findById(dto.getZoneId())
                .orElseThrow(() -> new RuntimeException("Zone not found with id: " + dto.getZoneId()));

        space.setCode(dto.getCode());
        space.setStatus(dto.getStatus());
        space.setIsReserved(dto.getIsReserved());
        space.setPriority(dto.getPriority());
        space.setZone(zone);

        Spaces updatedSpace = spacesRepository.save(space);
        
        notificationEventPublisher.publishSpaceUpdatedEvent(
            updatedSpace.getId().toString(),
            updatedSpace.getCode(),
            zone.getId().toString()
        );
        
        return mapToResponseDto(updatedSpace);
    }

    @Override
    public String deleteSpace(UUID id) {
        Spaces space = spacesRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Space not found with id: " + id));
        String code = space.getCode();
        UUID spaceId = space.getId();
        UUID zoneId = space.getZone().getId();
        
        spacesRepository.delete(space);
        
        notificationEventPublisher.publishSpaceDeletedEvent(
            spaceId.toString(),
            code,
            zoneId.toString()
        );
        
        return "Space with code '" + code + "' has been successfully deleted";
    }

    @Override
    public List<SpaceResponseDto> getAllSpaces() {
        return spacesRepository.findAll().stream()
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public SpaceResponseDto getSpaceById(UUID id) {
        Spaces space = spacesRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Space not found with id: " + id));
        return mapToResponseDto(space);
    }

    @Override
    public List<SpaceResponseDto> getSpacesByZone(UUID zoneId) {
        zoneRepository.findById(zoneId)
                .orElseThrow(() -> new RuntimeException("Zone not found with id: " + zoneId));
        return spacesRepository.findByZone_Id(zoneId).stream()
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<SpaceResponseDto> getAvailableSpaces() {
        return spacesRepository.findAll().stream()
                .filter(space -> SpacesStatus.AVAILABLE.equals(space.getStatus()) && !space.getIsReserved())
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public SpaceResponseDto getSpaceByCode(String code) {
        Spaces space = spacesRepository.findByCode(code)
                .orElseThrow(() -> new RuntimeException("Space not found with code: " + code));
        return mapToResponseDto(space);
    }

    @Override
    public SpaceResponseDto updateSpaceStatus(UUID id, String status) {
        Spaces space = spacesRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Space not found with id: " + id));
        
        try {
            SpacesStatus spacesStatus = SpacesStatus.valueOf(status.toUpperCase());
            space.setStatus(spacesStatus);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Invalid status: " + status + ". Valid values are: AVAILABLE, OCCUPIED, MAINTENANCE");
        }
        
        Spaces updatedSpace = spacesRepository.save(space);
        
        notificationEventPublisher.publishSpaceStatusUpdatedEvent(
            updatedSpace.getId().toString(),
            updatedSpace.getCode(),
            updatedSpace.getStatus().toString()
        );
        
        return mapToResponseDto(updatedSpace);
    }

    private SpaceResponseDto mapToResponseDto(Spaces space) {
        return SpaceResponseDto.builder()
                .id(space.getId())
                .code(space.getCode())
                .status(space.getStatus())
                .isReserved(space.getIsReserved())
                .priority(space.getPriority())
                .zoneId(space.getZone().getId())
                .zoneName(space.getZone().getName())
                .build();
    }
}
