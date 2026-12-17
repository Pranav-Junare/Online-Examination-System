package com.pranavjunare.OnlineExaminationSystem.Service;

import com.pranavjunare.OnlineExaminationSystem.Repo.Admin;
import com.pranavjunare.OnlineExaminationSystem.Repo.AdminRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class AuthenticateAdmin {
    private final AdminRepo adminRepo;
    public String signupAdmin(String adminName, String adminEmail, String adminPassword){

        if(adminRepo.existsByAdminName(adminName)) throw new IllegalArgumentException ("Admin already exists");
        Admin admin = new Admin();
        admin.setAdminEmail(adminEmail);
        admin.setAdminName(adminName);
        admin.setAdminPassword(adminPassword);
        adminRepo.save(admin);
        return "New account created for admin : "+ adminName+" with email : "+adminEmail+". And default marks set to null";
    }

    public String loginAdmin(String adminEmail, String adminPassword){
        if(!adminRepo.existsByAdminEmail(adminEmail)) throw new IllegalArgumentException("Admin email does not exist");
        Admin admin = adminRepo.findByAdminEmail(adminEmail);
        if(!(Objects.equals(adminEmail, admin.getAdminEmail())) && !(Objects.equals(adminPassword, admin.getAdminPassword()))) throw new IllegalArgumentException("Wrong credentials");
        return admin.getAdminName()+" has been logged in";
    }
}
