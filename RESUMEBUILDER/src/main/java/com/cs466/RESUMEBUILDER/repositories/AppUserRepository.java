package com.cs466.RESUMEBUILDER.repositories;
import com.cs466.RESUMEBUILDER.db_tables.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AppUserRepository extends JpaRepository<AppUser, Long> {
    Optional<AppUser> findUserByUsername(String username);
    boolean existsByUsername(String username);
}
