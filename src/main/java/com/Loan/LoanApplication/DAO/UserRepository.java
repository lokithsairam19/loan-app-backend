package com.Loan.LoanApplication.DAO;

import com.Loan.LoanApplication.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUserName(String userName);
    Optional<User> findByUserNameAndSecurityAnswer1AndSecurityAnswer2(String userName, String securityAnswer1, String securityAnswer2);
}
