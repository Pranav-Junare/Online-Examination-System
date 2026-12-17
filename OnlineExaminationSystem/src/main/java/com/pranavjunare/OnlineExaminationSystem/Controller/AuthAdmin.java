package com.pranavjunare.OnlineExaminationSystem.Controller;

import com.pranavjunare.OnlineExaminationSystem.Repo.Admin;
import com.pranavjunare.OnlineExaminationSystem.Repo.AdminRepo;
import com.pranavjunare.OnlineExaminationSystem.Service.AuthenticateAdmin;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth/admin")
@RequiredArgsConstructor
public class AuthAdmin {

    private final AdminRepo adminRepo;
    private final AuthenticateAdmin authenticateAdmin;

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody Admin admin, HttpSession session){
        try {
            String loginResult = authenticateAdmin.loginAdmin(admin.getAdminEmail(), admin.getAdminPassword());
            session.setAttribute("USER_EMAIL",admin.getAdminEmail());
            return ResponseEntity.status(HttpStatus.OK).body(loginResult);
        }
        catch (Exception e){
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }
    }

    @PostMapping("/signup")
    public ResponseEntity<String> signup(@RequestBody Admin admin, HttpSession session){
        try {
            String signupResult = authenticateAdmin.signupAdmin(admin.getAdminName(), admin.getAdminEmail(), admin.getAdminPassword());
            session.setAttribute("USER_EMAIL", admin.getAdminEmail());
            return ResponseEntity.status(HttpStatus.OK).body(signupResult);
        }
        catch (Exception e){
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }
    }
}
