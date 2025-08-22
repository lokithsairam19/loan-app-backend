package com.Loan.LoanApplication.DAO;

import com.Loan.LoanApplication.Entity.Coverage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CoverageRepository extends JpaRepository<Coverage, Integer> {
}
