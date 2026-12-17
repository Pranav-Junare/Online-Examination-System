package com.pranavjunare.OnlineExaminationSystem.Service;

import com.pranavjunare.OnlineExaminationSystem.Repo.User;
import com.pranavjunare.OnlineExaminationSystem.Repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class AuthenticateUser {
    private final UserRepo userRepo;
    public String signupUser(String userName, String userEmail, String userPassword){

        if(userRepo.existsByUserName(userName))
            throw new IllegalArgumentException ("User already exists");
        User user = new User();
        user.setUserEmail(userEmail);
        user.setUserName(userName);
        user.setLatestMarksInExamination(null);
        user.setUserPassword(userPassword);
        userRepo.save(user);
        return "New account created for user : "+ userName+" with email : "+userEmail+". And default marks set to null";
    }

    public String loginUser(String userEmail, String userPassword){
        if(!userRepo.existsByUserEmail(userEmail)) throw new IllegalArgumentException("User email does not exist");
        User user = userRepo.findByUserEmail(userEmail);
        if(!(Objects.equals(userEmail, user.getUserEmail())) && !(Objects.equals(userPassword, user.getUserPassword())))
            throw new IllegalArgumentException("Wrong credentials");

        return user.getUserName()+" has been logged in";
    }
}
