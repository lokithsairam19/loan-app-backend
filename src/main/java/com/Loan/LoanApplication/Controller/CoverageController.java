package com.Loan.LoanApplication.Controller;

import com.Loan.LoanApplication.DTO.coverage.CoverageRequestDTO;
import com.Loan.LoanApplication.Response.ResponseObject;
import com.Loan.LoanApplication.Service.CoverageService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/coverages")
@RequiredArgsConstructor
public class CoverageController {

    private final CoverageService service;

    @PostMapping
    public ResponseEntity<ResponseObject> addCoverage(@RequestBody CoverageRequestDTO dto) {
        return ResponseEntity.ok(service.addCoverage(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseObject> updateCoverage(
            @PathVariable int id, @RequestBody CoverageRequestDTO dto) {
        return ResponseEntity.ok(service.updateCoverage(id, dto));
    }

    @GetMapping
    public ResponseEntity<ResponseObject> getAllCoverages() {
        return ResponseEntity.ok(service.getAllCoverages());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseObject> getCoverageById(@PathVariable int id) {
        return ResponseEntity.ok(service.getCoverageById(id));
    }
}
