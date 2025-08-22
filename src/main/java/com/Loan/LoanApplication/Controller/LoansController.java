package com.Loan.LoanApplication.Controller;

import com.Loan.LoanApplication.DTO.loans.LoansRequestDTO;
import com.Loan.LoanApplication.Response.ResponseObject;
import com.Loan.LoanApplication.Service.LoansService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/loan")
@RequiredArgsConstructor
public class LoansController {

    private final LoansService service;

    @PostMapping
    public ResponseEntity<ResponseObject> addLoan(@RequestBody LoansRequestDTO dto) {
        return ResponseEntity.ok(service.addLoan(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseObject> getLoanById(@PathVariable int id) {
        return ResponseEntity.ok(service.getLoanById(id));
    }

    @GetMapping
    public ResponseEntity<ResponseObject> getAllPolicies() {
        return ResponseEntity.ok(service.getAllPolicies());
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<ResponseObject> getPoliciesByCustomer(@PathVariable int customerId) {
        return ResponseEntity.ok(service.getPoliciesByCustomerId(customerId));
    }
}
