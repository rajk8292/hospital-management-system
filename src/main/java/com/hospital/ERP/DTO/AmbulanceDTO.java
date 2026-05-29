package com.hospital.ERP.DTO;

import com.hospital.ERP.Entity.Ambulance;

public class AmbulanceDTO {

    private Long id;

    private String vehicleNumber;

    private String driverName;

    private String phone;

    private double latitude;

    private double longitude;

    private Ambulance.Status status;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public String getDriverName() {
        return driverName;
    }

    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public Ambulance.Status getStatus() {
        return status;
    }

    public void setStatus(Ambulance.Status status) {
        this.status = status;
    }
}
