package com.Loan.LoanApplication.DAO;

import com.Loan.LoanApplication.Entity.Loans;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface loansRepository extends JpaRepository<Loans, Integer> {
    List<Loans> findByCustomerCustomerId(int customerId);
}
