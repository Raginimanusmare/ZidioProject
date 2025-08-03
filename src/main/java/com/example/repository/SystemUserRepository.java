package com.example.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.entity.SystemUser;
import com.example.Enum.Role;

@Repository
public interface SystemUserRepository extends JpaRepository<SystemUser, Long> {
    List<SystemUser> findByRole(Role role); 
    SystemUser findByEmail(String email);
}

