package com.hospital.ERP.Entity;

import jakarta.persistence.*;

@Entity
public class Bed {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //private Long bedId;

    private String bedNumber;

    @Enumerated(EnumType.STRING)
    private BedStatus status;

    public enum BedStatus {
        AVAILABLE,
        OCCUPIED
    }
    public enum BedType {
        GENERAL,
        ICU,
        VENTILATOR
    }

    @Enumerated(EnumType.STRING)
    private BedType type;

    @ManyToOne
    private Patient patient;

    public BedType getType() {
        return type;
    }

    public void setType(BedType type) {
        this.type = type;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

//    public Long getBedId() {
//        return bedId;
//    }
//
//    public void setBedId(Long bedId) {
//        this.bedId = bedId;
//    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBedNumber() {
        return bedNumber;
    }

    public void setBedNumber(String bedNumber) {
        this.bedNumber = bedNumber;
    }


    public BedStatus getStatus() {
        return status;
    }

    public void setStatus(BedStatus status) {
        this.status = status;
    }
}
