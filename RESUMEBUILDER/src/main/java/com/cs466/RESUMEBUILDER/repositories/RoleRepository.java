package com.cs466.RESUMEBUILDER.repositories;

import com.cs466.RESUMEBUILDER.db_tables.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findRoleByName(String name);
}
