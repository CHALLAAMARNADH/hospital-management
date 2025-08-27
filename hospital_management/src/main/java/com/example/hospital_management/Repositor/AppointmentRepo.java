package com.example.hospital_management.Repositor;

import com.example.hospital_management.models.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepo extends JpaRepository<Appointment,Long> {
}
