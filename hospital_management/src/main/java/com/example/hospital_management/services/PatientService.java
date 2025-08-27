package com.example.hospital_management.services;

import com.example.hospital_management.models.Patient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.example.hospital_management.Repositor.PatientRepo;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class PatientService {
    @Autowired
    private PatientRepo repo;
    public Page<Patient> getAllPatients(int page, int size)
    {   Pageable p= PageRequest.of(page,size);
        return repo.findAll(p);

    }
    public Patient createPatient( Patient patient)
    {
        return repo.save(patient);
    }
    public Patient patientById( Long id )
    {
        return repo.findById(id).orElse(null);
    }
    public Patient updatePatient(Long id, Patient patient) {
        if (repo.existsById(id)) {
            patient.setId(id);
            return repo.save(patient);
        } else {
            return null;
        }
    }

    public Boolean deletePatient(Long id)
    {
        if(repo.existsById(id))
       {
        repo.deleteById(id);
        return true;
       }
        else {
            return false;
        }
    }

}
