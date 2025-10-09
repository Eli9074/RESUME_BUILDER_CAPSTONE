package com.cs466.RESUMEBUILDER.repositories;

import com.cs466.RESUMEBUILDER.db_tables.Project;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Project, Long> {

}
