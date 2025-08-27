package com.example.hospital_management.services;

import com.example.hospital_management.Repositor.BillRepo;
import com.example.hospital_management.models.Bill;
import com.example.hospital_management.models.Doctor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BillService {
    @Autowired
    private BillRepo repo;

    public Page<Bill> getAllBills(int page,int size) {
        Pageable p= PageRequest.of(page,size);
        return repo.findAll(p);
    }

    public Bill createBill(Bill b) {
        return repo.save(b);
    }

    public Bill billById(Long id) {
       return repo.findById(id).orElse(null);
    }

    public Bill  updateBill(Long id, Bill bill) {
        if (repo.existsById(id)) {
            bill.setId(id);
            return repo.save(bill);
        } else {
            return null;
        }
    }
    public boolean deleteBill(Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }
}
