package com.tss.spring_security.repository;

import com.tss.spring_security.entity.Role;
import com.tss.spring_security.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepo extends JpaRepository<Role , Long> {
    Role findByRoleName(String roleName);

}
