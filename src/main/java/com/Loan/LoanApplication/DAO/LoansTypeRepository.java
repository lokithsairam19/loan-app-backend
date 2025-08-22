package com.Loan.LoanApplication.DAO;

import com.Loan.LoanApplication.Entity.LoansType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoansTypeRepository extends JpaRepository<LoansType, Integer> {
}
