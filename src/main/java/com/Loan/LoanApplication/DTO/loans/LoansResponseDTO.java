package com.Loan.LoanApplication.DTO.loans;

import lombok.Data;

@Data
public class LoansResponseDTO {
    private int loanId;
    private String loanNumber;
    private double premium;

    private int coverageId;
    private int loanTypeId;
    private int customerId;

    private String createdAt;
    private String updatedAt;
}
