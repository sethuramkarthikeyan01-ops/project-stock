package com.example.Stockmanagement.Controller;

import com.example.Stockmanagement.model.Login;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/login")
public class LoginController {

    @PostMapping
    public ResponseEntity<String> check(@RequestBody Login login) {
        String userName = login.getEmail();
        String password = login.getPassword();

        if ("sethuramkarthikeyan01@gmail.com".equalsIgnoreCase(userName)
                && "sethu^2002".equals(password)) {
            return ResponseEntity.ok("Login Success ✅");
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid Credentials ❌");
        }
    }
}
