package com.Loan.LoanApplication.Service;

import com.Loan.LoanApplication.BO.UserBo;
import com.Loan.LoanApplication.Entity.User;
import com.Loan.LoanApplication.Response.ResponseObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class UserService {
	@Autowired
	private UserBo userbo;

	public ResponseObject findUserById(String userName, String passwd) {
		ResponseObject response = new ResponseObject();
		try {
			User user = userbo.getUserByUserName(userName);
			if (passwd.equals(user.getPassword())) {
				response.setSuccessMessage("Login successful");
			} else {
				response.setFailureMessage("Incorrect password");
			}
		} catch (Exception e) {
			response.setFailureMessage("Login failed: " + e.getMessage());
		}
		return response;
	}

	public ResponseObject createUser(String userName, String password, String name, String email, String securityAnswer1, String securityAnswer2) {
		ResponseObject response = new ResponseObject();
		try {
			try {
				userbo.getUserByUserName(userName);
				response.setFailureMessage("User with username " + userName + " already exists");
				return response;
			} catch (Exception e) {
				// User not found, continue with creation
			}

			User user = new User();
			user.setUserName(userName);
			user.setPassword(password);
			user.setName(name);
			user.setEmail(email);
			user.setSecurityAnswer1(securityAnswer1);
			user.setSecurityAnswer2(securityAnswer2);
			userbo.save(user);
			response.setSuccessMessage("User registered successfully");
		} catch (Exception e) {
			response.setFailureMessage("Registration failed: " + e.getMessage());
		}
		return response;
	}

	public ResponseObject resetPassword(String userName, String name, String email, String securityAnswer1, String securityAnswer2, String newPassword) {
		ResponseObject response = new ResponseObject();
		try {
			User user = userbo.getUserByUserName(userName);
			if (name.equals(user.getName()) && email.equals(user.getEmail()) &&
					securityAnswer1.equals(user.getSecurityAnswer1()) &&
					securityAnswer2.equals(user.getSecurityAnswer2())) {
				user.setPassword(newPassword);
				userbo.save(user);
				response.setSuccessMessage("Password reset successful");
			} else {
				response.setFailureMessage("Incorrect recovery details");
			}
		} catch (Exception e) {
			response.setFailureMessage("Reset failed: " + e.getMessage());
		}
		return response;
	}
}
