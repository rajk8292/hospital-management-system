package com.hospital.ERP.Controller;

import com.hospital.ERP.DTO.*;
import com.hospital.ERP.Entity.*;
import com.hospital.ERP.Repository.MedicalHistoryRepo;
import com.hospital.ERP.Repository.PatientRepo;
import com.hospital.ERP.Repository.UserRepo;
import com.hospital.ERP.Services.AppointmentService;
import com.hospital.ERP.Services.PatientService;
import com.hospital.ERP.Services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/patients")
public class    PatientController {

    @Autowired
    private PatientService patientService;

    @Autowired
    private PatientRepo patientRepo;

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private UserService userService;

    @Autowired
    private MedicalHistoryRepo medicalHistoryRepo;

    @Autowired
    private AppointmentService appointmentService;



    @GetMapping("/role/{PATIENT}")
    public List<PatientDTO> getPatientsByRole() {
        List<Patient> patients = patientRepo.findAllWithUser();
        return patients.stream()
                .map(p -> patientService.showByRole(p))
                .collect(Collectors.toList());
    }


    @PostMapping("/create")
    public Patient create(@RequestBody PatientDTO patientDTO){
        return patientService.registerPatient(patientDTO);
    }

    @PutMapping("/update/patients/{id}")
    public PatientDTO update(
            @PathVariable Long id,
            @RequestBody PatientDTO dto) {

        return patientService.updatePatient(id, dto);
    }

    @PostMapping("/medicalhistory/add")
    public MedicalHistoryDTO addHistory(@RequestBody MedicalHistoryDTO dto) {
        return patientService.addHistory(dto);
    }

    @GetMapping("/medicalhistory/{id}")
    public List<MedicalHistoryDTO> getHistory(@PathVariable Long id) {
        return patientService.getHistory(id);
    }

    //Patient Appointment Booking

    @PostMapping("/book")
    public AppointmentDTO bookAppointment(@RequestBody AppointmentDTO dto) {
        return appointmentService.bookAppointment(dto);
    }

    @GetMapping("/all")
    public List<AppointmentDTO> getAllAppointments() {
        return appointmentService.getAllAppointments();
    }

    @GetMapping("/{id}")
    public AppointmentDTO getById(@PathVariable Long id) {
        return appointmentService.getAppointmentById(id);
    }

    @GetMapping("/patients/{patientId}")
    public List<AppointmentDTO> getByPatient(@PathVariable Long patientId) {
        return appointmentService.getAppointmentsByPatient(patientId);
    }

    @GetMapping("/doctor/{doctorId}")
    public List<AppointmentDTO> getByDoctor(@PathVariable Long doctorId) {
        return appointmentService.getAppointmentsByDoctor(doctorId);
    }

    @PutMapping("/cancel/{id}")
    public AppointmentDTO cancelAppointment(@PathVariable Long id) {
        return appointmentService.cancelAppointment(id);
    }

    @GetMapping("/patient/{id}/history")
    public List<AppointmentDTO> getPatientHistory(@PathVariable Long id){
        return appointmentService.getPatientHistory(id);
    }

    //Emergency Registration for patients

    @PostMapping("/emergency/register")
    public EmergencyCase registerEmergency(@RequestBody EmergencyDTO emergencyDTO) {
        return patientService.registerEmergency(emergencyDTO);
    }

    @PutMapping("/emergency/update")
    public ResponseEntity<EmergencyCase> updateEmergency(@RequestBody EmergencyDTO dto) {
        return ResponseEntity.ok(patientService.updateEmergencyPatient(dto));
    }

    @GetMapping("/emergency/all")
    public ResponseEntity<List<EmergencyResponseDTO>> getAllEmergencyPatients() {
        return ResponseEntity.ok(patientService.getAllEmergencyPatients());
    }


    //Hospital Beds Management

    @PostMapping("/create/bed")
    public Bed createBed(@RequestBody BedDTO dto) {
        return patientService.createBed(dto);
    }

    @GetMapping("/all/beds")
    public List<BedDTO> getBeds() {
        return patientService.getAllBeds();
    }


@GetMapping("/beds/available/count")
public Map<String, Long> availableBeds() {

    long count = patientService.getAvailableBeds();

    return Map.of(
            "availableBeds", count
    );
}

    @PutMapping("/beds/update")
    public BedDTO updateBed(@RequestBody BedDTO dto) {
        return patientService.updateBed(dto);
    }
}
