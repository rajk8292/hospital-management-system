package com.hospital.ERP.Services;

import com.hospital.ERP.DTO.AmbulanceDTO;
import com.hospital.ERP.DTO.LocationDTO;
import com.hospital.ERP.Entity.Ambulance;
import com.hospital.ERP.Repository.AmbulanceRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AmbulanceService {

    @Autowired
    private AmbulanceRepo ambulanceRepo;


    public AmbulanceDTO createAmbulance(AmbulanceDTO dto) {
        Ambulance ambulance = new Ambulance();
        ambulance.setVehicleNumber(dto.getVehicleNumber());
        ambulance.setDriverName(dto.getDriverName());
        ambulance.setPhone(dto.getPhone());
        ambulance.setLatitude(dto.getLatitude());
        ambulance.setLongitude(dto.getLongitude());
        ambulance.setStatus(dto.getStatus());

        return mapToDTO(ambulanceRepo.save(ambulance)
        );
    }

    public List<AmbulanceDTO> getAllAmbulances() {
        return ambulanceRepo.findAll()
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    public AmbulanceDTO updateLocation(LocationDTO dto) {

        Ambulance ambulance = ambulanceRepo.findById(dto.getAmbulanceId()).orElseThrow(() -> new RuntimeException("Ambulance not found"));
        ambulance.setLatitude(dto.getLatitude());
        ambulance.setLongitude(dto.getLongitude());
        return mapToDTO(ambulanceRepo.save(ambulance)
        );
    }


    public AmbulanceDTO getLocation(Long id) {

        Ambulance ambulance = ambulanceRepo.findById(id).orElseThrow(() -> new RuntimeException("Ambulance not found"));
        return mapToDTO(ambulance);
    }

    public AmbulanceDTO updateStatus(Long id, Ambulance.Status status) {

        Ambulance ambulance = ambulanceRepo.findById(id).orElseThrow(() -> new RuntimeException("Ambulance not found"));
        ambulance.setStatus(status);
        return mapToDTO(ambulanceRepo.save(ambulance)
        );
    }
    public List<AmbulanceDTO> getByStatus(
            Ambulance.Status status) {

        return ambulanceRepo.findByStatus(status)
                .stream()
                .map(ambulance -> mapToDTO((Ambulance) ambulance))
                .toList();
    }

    public String deleteAmbulance(Long id) {
        ambulanceRepo.deleteById(id);
        return "Ambulance Deleted";
    }

    public long countByStatus(
            Ambulance.Status status) {
        return ambulanceRepo.countByStatus(status);
    }

    private AmbulanceDTO mapToDTO(Ambulance ambulance) {

        AmbulanceDTO dto = new AmbulanceDTO();
        dto.setId(ambulance.getId());
        dto.setVehicleNumber(ambulance.getVehicleNumber());
        dto.setDriverName(ambulance.getDriverName());
        dto.setPhone(ambulance.getPhone());
        dto.setLatitude(ambulance.getLatitude());
        dto.setLongitude(ambulance.getLongitude());
        dto.setStatus(ambulance.getStatus());

        return dto;
    }
}