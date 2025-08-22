package com.Loan.LoanApplication.Controller;

import com.Loan.LoanApplication.DTO.country.CountryRequestDTO;
import com.Loan.LoanApplication.Response.ResponseObject;
import com.Loan.LoanApplication.Service.CountryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/countries")
@RequiredArgsConstructor
public class CountryController {

    private final CountryService service;

    @PostMapping
    public ResponseEntity<ResponseObject> addCountry(@RequestBody CountryRequestDTO dto) {
        return ResponseEntity.ok(service.addCountry(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseObject> updateCountry(@PathVariable int id, @RequestBody CountryRequestDTO dto) {
        return ResponseEntity.ok(service.updateCountry(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseObject> deleteCountry(@PathVariable int id) {
        return ResponseEntity.ok(service.deleteCountry(id));
    }

    @GetMapping
    public ResponseEntity<ResponseObject> getAllCountries() {
        return ResponseEntity.ok(service.getAllCountries());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseObject> getCountryById(@PathVariable int id) {
        return ResponseEntity.ok(service.getCountryById(id));
    }
}
