package com.example.hospital_management.services;

import com.example.hospital_management.Repositor.AppointmentRepo;
import com.example.hospital_management.models.Appointment;
import com.example.hospital_management.models.Patient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentService {
    @Autowired
    private AppointmentRepo repo;

    public Page<Appointment> getAllAppointments(int page,int size)
    {
        Pageable p= PageRequest.of(page,size);
        return repo.findAll(p);

    }

    public Appointment createAppointment( Appointment appointment)
    {
        return repo.save(appointment);
    }

    public Appointment updateAppointment(Long id,Appointment p) {
        if (repo.existsById(id)) {
            p.setId(id);
            return repo.save(p);
        } else {
            return null;
        }
    }
    public Appointment AppointmentById( Long id )
    {
        return repo.findById(id).orElse(null);
    }

    public Boolean deleteAppointment(Long id)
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
