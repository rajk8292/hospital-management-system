package com.hospital.ERP.DTO;

import com.hospital.ERP.Entity.Bed;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

public class BedDTO {

    private Long bedId;
    private String bedNumber;
    private String type;
    
    @Enumerated(EnumType.STRING)
    private Bed.BedStatus status;
    private String patientName;

    private Long PatientId;

    private Long setId;


    public Long getPatientId() {
        return PatientId;
    }

    public void setPatientId(Long patientId) {
        PatientId = patientId;
    }

    public Long getSetId() {
        return setId;
    }

    public void setSetId(Long setId) {
        this.setId = setId;
    }

    public enum BedStatus {
        AVAILABLE,
        OCCUPIED
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public Bed.BedStatus getStatus() {
        return status;
    }

    public void setStatus(Bed.BedStatus status) {
        this.status = status;
    }

    public String getBedNumber() {
        return bedNumber;
    }

    public void setBedNumber(String bedNumber) {
        this.bedNumber = bedNumber;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Long getBedId() {
        return bedId;
    }

    public void setBedId(Long bedId) {
        this.bedId = bedId;
    }
}
