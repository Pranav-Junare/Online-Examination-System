package com.pranavjunare.OnlineExaminationSystem.Controller;

import com.pranavjunare.OnlineExaminationSystem.Repo.User;
import com.pranavjunare.OnlineExaminationSystem.Repo.UserRepo;
import com.pranavjunare.OnlineExaminationSystem.Service.AuthenticateUser;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth/user")
@RequiredArgsConstructor
public class AuthUser {

    private final UserRepo userRepo;
    private final AuthenticateUser authenticateUser;

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody User user, HttpSession session){
        try {
            String loginResult = authenticateUser.loginUser(user.getUserEmail(), user.getUserPassword());
            session.setAttribute("USER_EMAIL",user.getUserEmail());
            return ResponseEntity.status(HttpStatus.OK).body(loginResult);
        }
        catch (Exception e){
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }
    }

    @PostMapping("/signup")
    public ResponseEntity<String> signup(@RequestBody User user, HttpSession session){
        try {
            String signupResult = authenticateUser.signupUser(user.getUserName(), user.getUserEmail(), user.getUserPassword());
            session.setAttribute("USER_EMAIL", user.getUserEmail());
            return ResponseEntity.status(HttpStatus.OK).body(signupResult);
        }
        catch (Exception e){
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }
    }
}
