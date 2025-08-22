package com.Loan.LoanApplication.Exception;

public class CoverageException extends Exception {

    public CoverageException(String message) {
        super(message);
    }

    public CoverageException(String message, Throwable cause) {
        super(message, cause);
    }
}
