package com.hospital.ERP.Controller;

import com.hospital.ERP.DTO.AmbulanceDTO;
import com.hospital.ERP.DTO.LocationDTO;
import com.hospital.ERP.Entity.Ambulance;
import com.hospital.ERP.Repository.AmbulanceRepo;
import com.hospital.ERP.Services.AmbulanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/ambulance")
@CrossOrigin("*")
public class AmbulanceController {

    @Autowired
    private AmbulanceService ambulanceService;

    @Autowired
    private AmbulanceRepo ambulanceRepo;

    @PostMapping("/create")
    public AmbulanceDTO create(
            @RequestBody AmbulanceDTO dto) {

        return ambulanceService.createAmbulance(dto);
    }

    @GetMapping("/all")
    public List<AmbulanceDTO> getAll() {

        return ambulanceService.getAllAmbulances();
    }

    @PutMapping("/{id}/live-location")
    public Ambulance updateLiveLocation(@PathVariable Long id,
            @RequestBody Map<String, Double> location) {

        Ambulance ambulance = ambulanceRepo.findById(id).orElseThrow(() -> new RuntimeException("Ambulance not found"));

        ambulance.setLatitude(location.get("latitude"));
        ambulance.setLongitude(location.get("longitude"));

        return ambulanceRepo.save(ambulance);
    }

    @GetMapping("/{id}/location")
    public Map<String, Double> getLocation(@PathVariable Long id) {

        Ambulance ambulance = ambulanceRepo.findById(id).orElseThrow(() -> new RuntimeException("Ambulance not found"));

        Map<String, Double> response = new HashMap<>();

        response.put("latitude", ambulance.getLatitude());
        response.put("longitude", ambulance.getLongitude());

        return response;
    }

    @PutMapping("/{id}/status")
    public AmbulanceDTO updateStatus(@PathVariable Long id, @RequestParam Ambulance.Status status) {

        return ambulanceService.updateStatus(id, status);
    }

    @GetMapping("/status/{status}")
    public List<AmbulanceDTO> getByStatus(
            @PathVariable Ambulance.Status status) {
        return ambulanceService.getByStatus(status);
    }


    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        return ambulanceService.deleteAmbulance(id);
    }

    //count by status

    @GetMapping("/count/{status}")
    public long count(@PathVariable Ambulance.Status status) {

        return ambulanceService.countByStatus(status);

    }

}
