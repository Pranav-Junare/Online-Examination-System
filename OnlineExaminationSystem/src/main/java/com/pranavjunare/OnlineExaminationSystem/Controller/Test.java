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
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class Test {

    private final UserRepo userRepo;
    private final TakeTest takeTest;

    @GetMapping("/questionsDisplay")
    public ResponseEntity<?> showQuestion(HttpSession session){
        try {
            String userEmail = session.getAttribute("USER_EMAIL").toString();
            return ResponseEntity.status(HttpStatus.OK).body(takeTest.returnQuestion(userEmail));
        }
        catch (Exception e){
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }
    }

    @PostMapping("/submit")
    public ResponseEntity<String> submit(@RequestBody List<Character> answers, HttpSession session){
        try {
            String userEmail = session.getAttribute("USER_EMAIL").toString();
            User user = userRepo.findByUserEmail(userEmail);
            if (user == null) throw new IllegalArgumentException("User Not found");
            int correct = takeTest.checking(answers, userEmail);
            return ResponseEntity.status(HttpStatus.OK).body("Your score result is : "+correct);
        }
        catch (Exception e){
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }
    }
}
