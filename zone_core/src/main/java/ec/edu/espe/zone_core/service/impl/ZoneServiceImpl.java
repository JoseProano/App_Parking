package ec.edu.espe.zone_core.service.impl;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ec.edu.espe.zone_core.dto.ZoneRequestDto;
import ec.edu.espe.zone_core.dto.ZoneResponseDto;
import ec.edu.espe.zone_core.model.Zone;
import ec.edu.espe.zone_core.repository.ZoneRepository;
import ec.edu.espe.zone_core.service.ZoneServices;
import ec.edu.espe.zone_core.messaging.NotificationEventPublisher;

@Service
@Transactional
public class ZoneServiceImpl implements ZoneServices {

    @Autowired
    private ZoneRepository zoneRepository;

    @Autowired
    private NotificationEventPublisher notificationEventPublisher;

    @Override
    public ZoneResponseDto createZone(ZoneRequestDto dto) {
        Zone zone = new Zone();
        zone.setName(dto.getName());
        zone.setDescription(dto.getDescription());
        zone.setCapacity(dto.getCapacity());
        zone.setType(dto.getType());
        zone.setIsActive(dto.getIsActive() != null ? dto.getIsActive() : true);

        Zone savedZone = zoneRepository.save(zone);
        
        notificationEventPublisher.publishZoneCreatedEvent(
            savedZone.getId().toString(),
            savedZone.getName(),
            savedZone.getId().toString()
        );
        
        return mapToResponseDto(savedZone);
    }

    @Override
    public ZoneResponseDto updateZone(UUID id, ZoneRequestDto dto) {
        Zone zone = zoneRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Zone not found with id: " + id));

        zone.setName(dto.getName());
        zone.setDescription(dto.getDescription());
        zone.setCapacity(dto.getCapacity());
        zone.setType(dto.getType());
        zone.setIsActive(dto.getIsActive());

        Zone updatedZone = zoneRepository.save(zone);
        
        notificationEventPublisher.publishZoneUpdatedEvent(
            updatedZone.getId().toString(),
            updatedZone.getName(),
            updatedZone.getId().toString()
        );
        
        return mapToResponseDto(updatedZone);
    }

    @Override
    public String deleteZone(UUID id) {
        Zone zone = zoneRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Zone not found with id: " + id));
        String name = zone.getName();
        UUID zoneId = zone.getId();
        zoneRepository.delete(zone);
        
        notificationEventPublisher.publishZoneDeletedEvent(
            zoneId.toString(),
            name,
            zoneId.toString()
        );
        
        return "Zone '" + name + "' has been successfully deleted";
    }

    @Override
    public List<ZoneResponseDto> getAllZones() {
        return zoneRepository.findAll().stream()
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public ZoneResponseDto getZoneById(UUID id) {
        Zone zone = zoneRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Zone not found with id: " + id));
        return mapToResponseDto(zone);
    }

    private ZoneResponseDto mapToResponseDto(Zone zone) {
        return ZoneResponseDto.builder()
                .id(zone.getId())
                .name(zone.getName())
                .description(zone.getDescription())
                .capacity(zone.getCapacity())
                .type(zone.getType())
                .isActive(zone.getIsActive())
                .build();
    }
}
