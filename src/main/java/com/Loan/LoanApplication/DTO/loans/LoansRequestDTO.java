package com.Loan.LoanApplication.DTO.loans;

import lombok.Data;

@Data
public class LoansRequestDTO {
    private String loanNumber;
    private double premium;
    private int coverageId;
    private int policyTypeId;
    private int customerId;
}
