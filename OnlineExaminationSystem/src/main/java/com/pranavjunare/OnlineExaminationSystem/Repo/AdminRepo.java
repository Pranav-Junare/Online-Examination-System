package com.pranavjunare.OnlineExaminationSystem.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminRepo extends JpaRepository<Admin, Long> {
    boolean existsByAdminName(String adminName);

    boolean existsByAdminEmail(String adminEmail);

    Admin findByAdminEmail(String adminEmail);
}
