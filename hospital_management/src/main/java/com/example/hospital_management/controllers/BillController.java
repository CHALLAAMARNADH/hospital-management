package com.example.hospital_management.controllers;

import com.example.hospital_management.models.Bill;
import com.example.hospital_management.models.Patient;
import com.example.hospital_management.services.BillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v3")
public class BillController {

   @Autowired
   private BillService service;

    @GetMapping("/bills")
    public ResponseEntity<?> getAllBills(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "2") int size) {
        Page<Bill> bills = service.getAllBills(page,size);
        if (bills.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Bills data not found");
        }
        return ResponseEntity.ok(bills);


    }


    @PostMapping("/bills")
    public ResponseEntity<?> createBill(@RequestBody Bill bill) {
        try {
            Bill savedBill= service.createBill(bill);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedBill);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while creating Bill: " + e.getMessage());
        }
    }


    @GetMapping("bills/{id}")
    public ResponseEntity<?> getBillById(@PathVariable Long id) {
        Bill b = service.billById(id);
        if (b == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Bills not found with id: " + id);
        }
        return ResponseEntity.ok(b);
    }


    @PutMapping("bills/{id}")
    public ResponseEntity<?> updateBill(@PathVariable Long id, @RequestBody Bill bill) {
        try {
            Bill updatedBill = service.updateBill(id, bill);
            if (updatedBill == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Bill not found with id: " + id);
            }
            return ResponseEntity.ok(updatedBill);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while updating Bill: " + e.getMessage());
        }
    }


    @DeleteMapping("bills/{id}")
    public ResponseEntity<?> deleteBill(@PathVariable Long id) {
        try {
            boolean deleted = service.deleteBill(id);
            if (!deleted) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Bill not found with id: " + id);
            }
            return ResponseEntity.ok("Bill deleted successfully with id: " + id);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error while deleting Bill: " + e.getMessage());
        }
    }
}
