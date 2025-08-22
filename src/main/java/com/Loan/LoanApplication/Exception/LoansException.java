package com.Loan.LoanApplication.Exception;

public class LoansException extends Exception {
    public LoansException(String message) {
        super(message);
    }

    public LoansException(String message, Throwable cause) {
        super(message, cause);
    }
}
