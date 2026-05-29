package com.hospital.ERP.Repository;

import com.hospital.ERP.Entity.Ambulance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;

@Repository
public interface AmbulanceRepo extends JpaRepository<Ambulance,Long> {

    long countByStatus(Ambulance.Status status);

    Collection<Object> findByStatus(Ambulance.Status status);
}
