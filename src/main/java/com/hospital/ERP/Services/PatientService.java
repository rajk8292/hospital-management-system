package com.hospital.ERP.Services;

import com.hospital.ERP.DTO.*;
import com.hospital.ERP.Entity.*;
import com.hospital.ERP.Repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class PatientService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private PatientRepo patientRepo;

    @Autowired
    private MedicalHistoryRepo medicalHistoryRepo;

    @Autowired
    private BedRepo bedRepo;

    @Autowired
    private EmergencyCaseRepo emergencyCaseRepo;


    public Patient registerPatient(PatientDTO dto) {


        Patient patient = new Patient();

        if (dto.getAge() != null) patient.setAge(dto.getAge());
        if (dto.getGender() != null) patient.setGender(dto.getGender());
        if (dto.getAddress() != null) patient.setAddress(dto.getAddress());
        if(dto.getEmergencyContact()!=null) patient.setEmergencyContact(dto.getEmergencyContact());
        if(dto.getBloodGroup()!=null) patient.setBloodGroup(dto.getBloodGroup());
        patient.setType("NORMAL");
        Users user = new Users();

        if (dto.getUser() != null) {

            UserDto userDto = dto.getUser();

            if (userDto.getName() != null) {
                user.setName(userDto.getName());
            }

            if (userDto.getEmail() != null) {
                user.setEmail(userDto.getEmail());
            }

            if (userDto.getPhoneNo() != null) {
                user.setPhoneNo(userDto.getPhoneNo());
            }
        }

        user.setRole(Users.Role.PATIENT);

        user = userRepo.save(user);

        patient.setUser(user);

        return patientRepo.save(patient);
    }


    public PatientDTO showByRole(Patient patient) {

        PatientDTO dto = new PatientDTO();

        dto.setUserId(
                patient.getUser() != null ? patient.getUser().getId() : null
        );
        dto.setGender(patient.getGender());
        dto.setAge(patient.getAge());
        dto.setAddress(patient.getAddress());
        dto.setBloodGroup(patient.getBloodGroup());
        dto.setEmergencyContact(patient.getEmergencyContact());
        dto.setType(patient.getType());


        if (patient.getUser() != null) {
            UserDto userDTO = new UserDto();
            userDTO.setName(patient.getUser().getName());
            userDTO.setEmail(patient.getUser().getEmail());
            userDTO.setPhoneNo(patient.getUser().getPhoneNo());
            userDTO.setRole(patient.getUser().getRole());
            userDTO.setStatus(patient.getUser().getStatus());
            userDTO.setCreatedAT(patient.getUser().getCreatedAT());
            userDTO.setUpdatedAT(patient.getUser().getUpdatedAT());
            dto.setUser(userDTO);
        }
        return dto;
    }



    public PatientDTO updatePatient(Long id, PatientDTO dto) {

        Patient patient = patientRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        Users user = patient.getUser();

        if (dto.getUser() != null) {

            UserDto userD = dto.getUser();

            if (userD.getName() != null) {
                user.setName(userD.getName());
            }

            if (userD.getEmail() != null) {
                user.setEmail(userD.getEmail());
            }

            if (userD.getPhoneNo() != null) {
                user.setPhoneNo(userD.getPhoneNo());
            }
        }

        user.setRole(Users.Role.PATIENT);

        if (dto.getAge() != null) patient.setAge(dto.getAge());
        if (dto.getAddress() != null) patient.setAddress(dto.getAddress());
        if (dto.getBloodGroup() != null) patient.setBloodGroup(dto.getBloodGroup());
        if (dto.getType() != null) patient.setType(dto.getType());

        patient = patientRepo.save(patient);

        PatientDTO res = new PatientDTO();

        res.setId(patient.getId());

        Users users = patient.getUser();

        if (dto.getUser() != null) {

            UserDto userD = dto.getUser();

            if (userD.getName() != null) {
                user.setName(userD.getName());
            }

            if (userD.getEmail() != null) {
                user.setEmail(userD.getEmail());
            }

            if (userD.getPhoneNo() != null) {
                user.setPhoneNo(userD.getPhoneNo());
            }
        }

        res.setAge(patient.getAge());
        res.setAddress(patient.getAddress());
        res.setBloodGroup(patient.getBloodGroup());
        res.setType(patient.getType());

        return res;
    }

    public MedicalHistoryDTO addHistory(MedicalHistoryDTO dto) {

        Patient patient = patientRepo.findById(dto.getPatientId())
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        MedicalHistory history = new MedicalHistory();
        history.setDisease(dto.getDisease());
        history.setDiagnosis(dto.getDiagnosis());
        history.setPrescription(dto.getPrescription());
        history.setNotes(dto.getNotes());
        history.setVisitDate(LocalDate.now());
        history.setPatient(patient);

        history = medicalHistoryRepo.save(history);

        MedicalHistoryDTO res = new MedicalHistoryDTO();

        res.setPatientId(history.getId());
        res.setPatientId(patient.getId());

        res.setDiagnosis(history.getDiagnosis());
        res.setDisease(history.getDisease());
        res.setPrescription(history.getPrescription());
        res.setNotes(history.getNotes());

        if (patient.getUser() != null) {
            res.setPatientName(patient.getUser().getName());
        }

        return res;
    }

    public List<MedicalHistoryDTO> getHistory(Long id) {

        List<MedicalHistory> list = medicalHistoryRepo.findByPatientId(id);

        return list.stream().map(h -> {

            MedicalHistoryDTO dto = new MedicalHistoryDTO();

            dto.setPatientId(h.getId());
            dto.setPatientId(h.getPatient().getId());
            dto.setDiagnosis(h.getDiagnosis());
            dto.setDisease(h.getDisease());
            dto.setPrescription(h.getPrescription());
            dto.setNotes(h.getNotes());


            if (h.getPatient().getUser() != null) {
                dto.setPatientName(
                        h.getPatient().getUser().getName()
                );
            }

            return dto;

        }).toList();
    }

    //EmergencyCase Patient Registrations and Assign Bed

    public EmergencyCase registerEmergency(EmergencyDTO dto) {

        Patient patient = new Patient();
        patient.setAge(dto.getAge());
        patient.setGender(dto.getGender());
        patient.setAddress(dto.getAddress());
        patient.setEmergencyContact(dto.getEmergencyContact());
        patient.setBloodGroup(dto.getBloodGroup());
        patient.setType("EMERGENCY");

        patient = patientRepo.save(patient);

        Users user = null;

        if (dto.getName() != null || dto.getEmail() != null || dto.getPhoneNo() != null) {

            user = new Users();

            if (dto.getName() != null) user.setName(dto.getName());
            if (dto.getEmail() != null) user.setEmail(dto.getEmail());
            if (dto.getPhoneNo() != null) user.setPhoneNo(dto.getPhoneNo());
            user.setStatus(Users.Status.ACTIVE);
            user.setCreatedAT(LocalDateTime.now());
            user.setUpdatedAT(LocalDateTime.now());

            user.setRole(Users.Role.PATIENT);

            user = userRepo.save(user);

            patient.setUser(user);
        }

        EmergencyCase ec = new EmergencyCase();
        ec.setPatient(patient);
        ec.setUnknownPatient(true);

        ec = emergencyCaseRepo.save(ec);

        ec.setEmergencyCode(generateCode(ec.getId()));
        ec.setStatus(EmergencyCase.EmergencyStatus.ADMITTED);
        ec.setArrivalTime(LocalTime.now());

        Bed bed = bedRepo.findFirstByStatus(Bed.BedStatus.AVAILABLE);
        if (bed == null) {
            throw new RuntimeException("No beds available");
        }
        bed.setStatus(Bed.BedStatus.OCCUPIED);
        bed.setPatient(patient);
        bedRepo.save(bed);
        ec.setBed(bed);

        return emergencyCaseRepo.save(ec);
    }

    private String generateCode(Long id) {
        return String.format("EMR%04d", id);
    }

    public EmergencyCase updateEmergencyPatient(EmergencyDTO emergencyDTO) {

        EmergencyCase ec = emergencyCaseRepo.findById(emergencyDTO.getEmergencyCode)
                .orElseThrow(() -> new RuntimeException("Emergency case not found"));

        Patient patient = ec.getPatient();
        Users user = patient.getUser();

        if (user == null) {
            user = new Users();
        }
        user.setName(emergencyDTO.getName());
        user.setEmail(emergencyDTO.getEmail());
        user.setPhoneNo(emergencyDTO.getPhoneNo());
        user.setCreatedAT(LocalDateTime.now());
        user.setUpdatedAT(LocalDateTime.now());
        user.setRole(Users.Role.PATIENT);

        user = userRepo.save(user);
        patient.setUser(user);

        patient.setAge(emergencyDTO.getAge());
        patient.setAddress(emergencyDTO.getAddress());
        patient.setBloodGroup(emergencyDTO.getBloodGroup());

        patientRepo.save(patient);
        ec.setUnknownPatient(false);

        return emergencyCaseRepo.save(ec);
    }

    public List<EmergencyResponseDTO> getAllEmergencyPatients() {

        List<EmergencyCase> list = emergencyCaseRepo.findAll();

        List<EmergencyResponseDTO> response = new ArrayList<>();

        for (EmergencyCase ec : list) {

            EmergencyResponseDTO dto = new EmergencyResponseDTO();

            dto.setEmergencyId(ec.getId());
            dto.setEmergencyCode(ec.getEmergencyCode());
            dto.setStatus(ec.getStatus().name());

            dto.setBedNumber(ec.getBed().getBedNumber());

            Patient p = ec.getPatient();

            if (p != null) {
                dto.setPatientId(p.getId());
                dto.setAge(p.getAge());
                dto.setGender(p.getGender());

                if (p.getUser() != null) {
                    dto.setName(p.getUser().getName());
                    dto.setEmail(p.getUser().getEmail());
                    //dto.setPhoneNo(p.getUser().getPhoneNo());
                }
            }
            response.add(dto);
        }
        return response;
    }

    // bed management for emergency patients
    public Bed createBed(BedDTO dto) {

        Bed bed = new Bed();

        bed.setBedNumber(dto.getBedNumber());

        bed.setType(Bed.BedType.valueOf(dto.getType().toUpperCase()));

        bed.setStatus(Bed.BedStatus.AVAILABLE);

        return bedRepo.save(bed);
    }

    public List<BedDTO> getAllBeds() {

        List<Bed> beds = bedRepo.findAll();

        return beds.stream().map(bed -> {

            BedDTO dto = new BedDTO();

            dto.setBedNumber(bed.getBedNumber());
            dto.setType(bed.getType().name());
            dto.setPatientId(bed.getPatient().getId());
            //dto.setBedId(bed.getBedId());
            dto.setSetId(bed.getId());
            dto.setStatus(bed.getStatus());

            if (bed.getPatient() != null &&
                    bed.getPatient().getUser() != null) {

                dto.setPatientName(
                        bed.getPatient().getUser().getName()
                );
            }

            return dto;

        }).toList();
    }

    public long getAvailableBeds() {
        return bedRepo.countByStatus(Bed.BedStatus.AVAILABLE);
    }

    //update bed details

    public BedDTO updateBed(BedDTO dto) {

        if (dto.getBedId() == null) {
            throw new RuntimeException("Bed ID is required");
        }

        Bed bed = bedRepo.findById(dto.getBedId())
                .orElseThrow(() -> new RuntimeException("Bed not found"));

        if (dto.getBedNumber() != null) {
            bed.setBedNumber(dto.getBedNumber());
        }

        if (dto.getType() != null) {
            bed.setType(Bed.BedType.valueOf(dto.getType().toUpperCase()));
        }
        if (dto.getStatus() != null) {

            Bed.BedStatus status = dto.getStatus();

            if (status == Bed.BedStatus.AVAILABLE) {
                bed.setPatient(null);
            }

            if (status == Bed.BedStatus.OCCUPIED && dto.getPatientId() == null) {
                throw new RuntimeException("Patient required for OCCUPIED bed");
            }

            bed.setStatus(status);
        }

        if (dto.getPatientId() != null) {

            Patient patient = patientRepo.findById(dto.getPatientId())
                    .orElseThrow(() -> new RuntimeException("Patient not found"));

            bed.setPatient(patient);
            bed.setStatus(Bed.BedStatus.OCCUPIED);
        }

        bed = bedRepo.save(bed);

        BedDTO res = new BedDTO();
        //res.setBedId(bed.getBedId());
        res.setBedNumber(bed.getBedNumber());
        res.setType(bed.getType().name());
        res.setStatus(bed.getStatus());

        if (bed.getPatient() != null) {
            res.setPatientId(bed.getPatient().getId());

            if (bed.getPatient().getUser() != null) {
                res.setPatientName(
                        bed.getPatient().getUser().getName()
                );
            }
        }

        return res;
    }

}