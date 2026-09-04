package com.hospitalManagementSystem.repository;

import com.hospitalManagementSystem.entity.Appointments;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointments,Long> {
}
