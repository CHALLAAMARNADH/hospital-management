package com.example.hospital_management.controllers;

import com.example.hospital_management.models.Appointment;
import com.example.hospital_management.models.Patient;
import com.example.hospital_management.services.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v4")
public class AppointmentController {
  @Autowired
  private AppointmentService service;

    @GetMapping("/appointment")
    public ResponseEntity<?> getAllAppointments(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "2") int size) {
        Page<Appointment> a = service.getAllAppointments(page,size);
        if (a.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Appointments  data not found");
        }
        return ResponseEntity.ok(a);
    }


    @PostMapping("/appointment")
    public ResponseEntity<?> createAppointment(@RequestBody Appointment appointment) {
        try {
            Appointment s = service.createAppointment(appointment);
            return ResponseEntity.status(HttpStatus.CREATED).body(s);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while creating appointment: " + e.getMessage());
        }
    }


    @GetMapping("appointment/{id}")
    public ResponseEntity<?> getAppointmentById(@PathVariable Long id) {
       Appointment a = service.AppointmentById(id);
        if (a == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Appointment not found with id: " + id);
        }
        return ResponseEntity.ok(a);

    }


    @PutMapping("appointment/{id}")
    public ResponseEntity<?> updateAppointment(@PathVariable Long id, @RequestBody Appointment appointment) {
        try {
            Appointment u = service.updateAppointment(id, appointment);
            if (u == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Appointment not found with id: " + id);
            }
            return ResponseEntity.ok(u);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while updating appointment: " + e.getMessage());
        }
    }


    @DeleteMapping("appointment/{id}")
    public ResponseEntity<?> deleteAppointment(@PathVariable Long id)
    {
        try {
            boolean d = service.deleteAppointment(id);
            if (!d) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Appointment not found with id: " + id);
            }
            return ResponseEntity.ok("Appointment deleted successfully with id: " + id);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while deleting appointment: " + e.getMessage());
        }
    }
}

