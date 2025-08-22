package com.Loan.LoanApplication.Controller;

import com.Loan.LoanApplication.DTO.loansType.LoansTypeRequestDTO;
import com.Loan.LoanApplication.Response.ResponseObject;
import com.Loan.LoanApplication.Service.LoansTypeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/loans-types")
@RequiredArgsConstructor
public class LoansTypeController {

    private final LoansTypeService service;

    @PostMapping
    public ResponseEntity<ResponseObject> add(@RequestBody LoansTypeRequestDTO dto) {
        return ResponseEntity.ok(service.add(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseObject> update(@PathVariable int id, @RequestBody LoansTypeRequestDTO dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @GetMapping
    public ResponseEntity<ResponseObject> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseObject> getById(@PathVariable int id) {
        return ResponseEntity.ok(service.getById(id));
    }
}
