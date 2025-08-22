package com.Loan.LoanApplication.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;

@Getter
@Entity
@Table(name = "user")
public class User {

	@Id
	@Column(name = "username")
	private String userName;

	@Column(nullable = false)
	private String password;

	@Column(nullable = false)
	private String name;

	@Column(nullable = false)
	private String email;

	@Column(name = "security_answer1")
	private String securityAnswer1;

	@Column(name = "security_answer2")
	private String securityAnswer2;


    public void setUserName(String userName) {
		this.userName = userName;
	}

    public void setPassword(String password) {
		this.password = password;
	}

    public void setName(String name) {
		this.name = name;
	}

    public void setEmail(String email) {
		this.email = email;
	}

    public void setSecurityAnswer1(String securityAnswer1) {
		this.securityAnswer1 = securityAnswer1;
	}

    public void setSecurityAnswer2(String securityAnswer2) {
		this.securityAnswer2 = securityAnswer2;
	}
}
