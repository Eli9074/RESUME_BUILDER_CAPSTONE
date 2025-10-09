package com.cs466.RESUMEBUILDER.repositories;
import com.cs466.RESUMEBUILDER.db_tables.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface AppUserRepository extends JpaRepository<AppUser, Long> {

    @Query("select u.id from AppUser u where u.username = :username")
    Optional<Long> findIdByUsername(String username);
    Optional<AppUser> findUserByUsername(String username);

    boolean existsByUsername(String username);
}
