package com.cs466.RESUMEBUILDER.db_tables;

import jakarta.persistence.*;

@Entity
@Table(name = "tech_proficiencies")
public class TechProficiency {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "language", length = 150)
    private String language;

    @Column(name = "description", length = 150)
    private String description;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
