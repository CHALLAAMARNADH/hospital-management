package com.example.hospital_management.controllers;

import com.example.hospital_management.models.Doctor;
import com.example.hospital_management.models.Patient;
import com.example.hospital_management.services.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/v2")
public class DoctorController {
    @Autowired
    private DoctorService service;

    @GetMapping("/doctors")
    public ResponseEntity<?> getaAllDoctors(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "2") int size)
    {  Page<Doctor> d=service.getAllDoctors(page,size);
        if(d.isEmpty())
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Doctor data not found");
        }
        else {
            return ResponseEntity.ok(d);
        }

    }

    @PostMapping("/doctors")
    public ResponseEntity<?> createDoctor(@RequestBody Doctor doctor)
    {
      try
      {
          Doctor d=service.createDoctor(doctor);
          return ResponseEntity.status(HttpStatus.CREATED).body(d);
      }
      catch(Exception e)
      {
          return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                  .body("error while creating doctor data"+e.getMessage());
      }


    }
    @GetMapping("doctors/{id}")
    public ResponseEntity<?> DoctorById(@PathVariable Long id )
    {
        Doctor d=service.DoctorById(id);
        if(d==null)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("doctor data not found for id"+ id);
        }
        else {
            return ResponseEntity.ok(d);
        }

    }
    @PutMapping("doctors/{id}")
    public ResponseEntity<?> updateDoctor(@PathVariable Long id,@RequestBody Doctor doctor)
    {
        try {
            Doctor updatedDoctor = service.updateDoctor(id, doctor);
            if (updatedDoctor == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("doctor not found with id: " + id);
            }
            return ResponseEntity.ok(updatedDoctor);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while updating doctor: " + e.getMessage());
        }
    }
    @DeleteMapping("doctors/{id}")
    public ResponseEntity<?> deleteDoctor(@PathVariable Long id)
    {  try {
        boolean b = service.deleteDoctor(id);
        if(!b)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Data not found with doctor id:"+ id);
        }
        return ResponseEntity.ok("Doctor deleted successfully with id: " + id);
      }
      catch (Exception e)
      {
          return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                  .body("Error while deleting the doctor id");
      }

    }
}
