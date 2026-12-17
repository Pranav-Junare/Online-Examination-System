package com.pranavjunare.OnlineExaminationSystem.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<User, Long> {

    boolean existsByUserName(String userName);

    boolean existsByUserEmail(String userEmail);

    User findByUserEmail(String userEmail);
}
