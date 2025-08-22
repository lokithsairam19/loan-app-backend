package com.Loan.LoanApplication;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class LoanApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(LoanApplication.class, args);
	}
}
