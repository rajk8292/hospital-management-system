package com.hospital.ERP.Repository;

import com.hospital.ERP.Entity.MedicalHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MedicalHistoryRepo extends JpaRepository<MedicalHistory,Long> {

    List<MedicalHistory> findByPatientId(Long id);
}
