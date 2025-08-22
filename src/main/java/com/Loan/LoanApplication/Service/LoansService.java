package com.Loan.LoanApplication.Service;

import com.Loan.LoanApplication.BO.LoansBO;
import com.Loan.LoanApplication.DTO.loans.LoansRequestDTO;
import com.Loan.LoanApplication.DTO.loans.LoansResponseDTO;
import com.Loan.LoanApplication.Exception.LoansException;
import com.Loan.LoanApplication.Response.ResponseObject;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class LoansService {

    private final LoansBO bo;

    public ResponseObject addLoan(LoansRequestDTO dto) {
        ResponseObject response = new ResponseObject();
        try {
            LoansResponseDTO LoanDTO = bo.addLoan(dto);
            response.setSuccessMessage("Loans added successfully");
            response.setLoanDTO(LoanDTO);
        } catch (LoansException e) {
            response.setFailureMessage("Error: " + e.getMessage());
            log.error("Error in addLoan", e);
        }
        return response;
    }

    public ResponseObject getLoanById(int id) {
        ResponseObject response = new ResponseObject();
        try {
            LoansResponseDTO LoanDTO = bo.getLoanById(id);
            response.setLoanDTO(LoanDTO);
        } catch (LoansException e) {
            response.setFailureMessage("Error: " + e.getMessage());
            log.error("Error in getLoanById", e);
        }
        return response;
    }

    public ResponseObject getAllPolicies() {
        ResponseObject response = new ResponseObject();
        try {
            List<LoansResponseDTO> policies = bo.getAllLoans();
            response.setLoanListDTO(policies);
        } catch (LoansException e) {
            response.setFailureMessage("Error fetching policies: " + e.getMessage());
            log.error("Error in getAllPolicies", e);
        }
        return response;
    }

    public ResponseObject getPoliciesByCustomerId(int customerId) {
        ResponseObject response = new ResponseObject();
        try {
            List<LoansResponseDTO> policies = bo.getLoansByCustomerId(customerId);
            response.setLoanListDTO(policies);
        } catch (LoansException e) {
            response.setFailureMessage("Error fetching policies for Customer ID: " + customerId + " - " + e.getMessage());
            log.error("Error in getPoliciesByCustomerId", e);
        }
        return response;
    }
}
