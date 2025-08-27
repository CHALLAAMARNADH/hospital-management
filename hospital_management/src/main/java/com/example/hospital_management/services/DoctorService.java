package com.example.hospital_management.services;

import com.example.hospital_management.models.Doctor;
import com.example.hospital_management.Repositor.DoctorRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepo repo;


    public Page<Doctor> getAllDoctors(int page,int size) {
        Pageable p= PageRequest.of(page,size);
        return repo.findAll(p);
    }


    public Doctor createDoctor(Doctor doctor) {
        return repo.save(doctor);
    }


    public Doctor DoctorById(Long id) {
        Optional<Doctor> d = repo.findById(id);
        return d.orElse(null);
    }


    public Doctor updateDoctor(Long id, Doctor doctor) {
        if (repo.existsById(id)) {
            doctor.setId(id);
            return repo.save(doctor);
        } else {
            return null;
        }
    }


    public boolean deleteDoctor(Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }
}
