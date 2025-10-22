package com.cs466.RESUMEBUILDER.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cs466.RESUMEBUILDER.db_tables.Award;
public interface AwardRepository extends JpaRepository<Award, Long> {
 List<Award> findAllByUser_Id(Long userId);
}
