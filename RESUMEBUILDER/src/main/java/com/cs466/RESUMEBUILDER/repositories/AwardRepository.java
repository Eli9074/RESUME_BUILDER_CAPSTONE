package com.cs466.RESUMEBUILDER.repositories;

import com.cs466.RESUMEBUILDER.db_tables.Award;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AwardRepository extends JpaRepository<Award, Long> {
 List<Award> findAllByUser_Id(Long userId);
  
}

