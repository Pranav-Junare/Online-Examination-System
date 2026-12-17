package com.pranavjunare.OnlineExaminationSystem.Controller;

import com.pranavjunare.OnlineExaminationSystem.Repo.User;
import com.pranavjunare.OnlineExaminationSystem.Repo.UserRepo;
import com.pranavjunare.OnlineExaminationSystem.Service.TakeTest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/dashboard")
public class DashBoard {

    private final UserRepo userRepo;
    private final TakeTest takeTest;

    @GetMapping("/infoAbtUser")
    public ResponseEntity<String> infoAbtUser(HttpSession session){
        try {
            String userEmail = (String) session.getAttribute("USER_EMAIL");
            User user = userRepo.findByUserEmail(userEmail);
            if(user==null) throw new IllegalArgumentException("User not found");
            return ResponseEntity.status(HttpStatus.OK).body("Welcome "+user.getUserName()+"\nYour previous marks are: "+(user.getLatestMarksInExamination()==null?"No exam given yet":user.getLatestMarksInExamination()));
        }
        catch (Exception e){
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }
    }

    @PostMapping("/takeTest")
    public ResponseEntity<?> takeTest(HttpSession session){
        try {
            String userEmail = session.getAttribute("USER_EMAIL").toString();
            String testAvail = takeTest.canTakeTest(userEmail);

            return ResponseEntity.status(HttpStatus.OK).body(testAvail);
        }
        catch (Exception e){
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }
    }

}
