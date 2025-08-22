package com.Loan.LoanApplication.BO;

import com.Loan.LoanApplication.DAO.UserRepository;
import com.Loan.LoanApplication.Entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class UserBo {
    @Autowired
    private UserRepository userRepository;

    public User getUserByUserName(String userName) throws Exception {
        return userRepository.findByUserName(userName)
                .orElseThrow(() -> new Exception("User not found with username: " + userName));
    }

    public void save(User user) {
        userRepository.save(user);
    }
}
