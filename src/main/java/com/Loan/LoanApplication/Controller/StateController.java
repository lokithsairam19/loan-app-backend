package com.Loan.LoanApplication.Controller;

import com.Loan.LoanApplication.DTO.state.StateRequestDTO;
import com.Loan.LoanApplication.Response.ResponseObject;
import com.Loan.LoanApplication.Service.StateService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/states")
@RequiredArgsConstructor
//@CrossOrigin(origins = "http://localhost:3005")
public class StateController {

    private final StateService service;

    @PostMapping
    public ResponseEntity<ResponseObject> addState(@RequestBody StateRequestDTO dto) {
        return ResponseEntity.ok(service.addState(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseObject> updateState(@PathVariable int id, @RequestBody StateRequestDTO dto) {
        return ResponseEntity.ok(service.updateState(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseObject> deleteState(@PathVariable int id) {
        return ResponseEntity.ok(service.deleteState(id));
    }

    @GetMapping
    public ResponseEntity<ResponseObject> getAllStates() {
        return ResponseEntity.ok(service.getAllStates());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseObject> getStateById(@PathVariable int id) {
        return ResponseEntity.ok(service.getStateById(id));
    }
}