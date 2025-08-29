package com.Loan.LoanApplication.Controller;

import com.Loan.LoanApplication.DTO.RegisterRequest;
import com.Loan.LoanApplication.DTO.ResetPasswordRequest;
import com.Loan.LoanApplication.Response.ResponseObject;
import com.Loan.LoanApplication.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
@CrossOrigin(origins = {"http://localhost:3000", "http://frontend:3000"})
public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping("/login/{userName}/{password}")
    public ResponseObject login(@PathVariable String userName, @PathVariable String password) {
        return userService.findUserById(userName, password);
    }

    @PostMapping("/register")
    public ResponseObject register(@RequestBody RegisterRequest request) {
        return userService.createUser(
                request.getUserName(),
                request.getPassword(),
                request.getName(),
                request.getEmail(),
                request.getSecurityAnswer1(),
                request.getSecurityAnswer2()
        );
    }

    @PostMapping("/reset-password")
    public ResponseObject resetPassword(@RequestBody ResetPasswordRequest request) {
        return userService.resetPassword(
                request.getUserName(),
                request.getName(),
                request.getEmail(),
                request.getSecurityAnswer1(),
                request.getSecurityAnswer2(),
                request.getNewPassword()
        );
    }
}
