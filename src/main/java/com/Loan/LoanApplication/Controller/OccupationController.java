package com.Loan.LoanApplication.Controller;

import com.Loan.LoanApplication.DTO.occupation.OccupationRequestDTO;
import com.Loan.LoanApplication.Response.ResponseObject;
import com.Loan.LoanApplication.Service.OccupationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/occupations")
@RequiredArgsConstructor
public class OccupationController {

    private final OccupationService service;

    @PostMapping
    public ResponseEntity<ResponseObject> addOccupation(@RequestBody OccupationRequestDTO dto) {
        return ResponseEntity.ok(service.addOccupation(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseObject> updateOccupation(@PathVariable int id, @RequestBody OccupationRequestDTO dto) {
        return ResponseEntity.ok(service.updateOccupation(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseObject> deleteOccupation(@PathVariable int id) {
        return ResponseEntity.ok(service.deleteOccupation(id));
    }

    @GetMapping
    public ResponseEntity<ResponseObject> getAllOccupations() {
        return ResponseEntity.ok(service.getAllOccupations());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseObject> getOccupationById(@PathVariable int id) {
        return ResponseEntity.ok(service.getOccupationById(id));
    }
}