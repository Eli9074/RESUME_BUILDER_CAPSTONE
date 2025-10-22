package com.cs466.RESUMEBUILDER.repositories;

import com.cs466.RESUMEBUILDER.db_tables.TechProficiency;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TechProficiencyRepository extends JpaRepository<TechProficiency, Long> {

    List<TechProficiency> findAllByUser_Id(Long userId);
}
