package com.cs466.RESUMEBUILDER.db_tables;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "awards")
public class Award {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "award_type", length = 150)
    private String awardType;

    @Column(name = "award_description", length = 150)
    private String awardDescription;

    @Column(name = "date_recieved")
    private LocalDate dateRecieved;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAwardType() {
        return awardType;
    }

    public void setAwardType(String awardType) {
        this.awardType = awardType;
    }

    public String getAwardDescription() {
        return awardDescription;
    }

    public void setAwardDescription(String awardDescription) {
        this.awardDescription = awardDescription;
    }

    public LocalDate getDateRecieved() {
        return dateRecieved;
    }

    public void setDateRecieved(LocalDate dateRecieved) {
        this.dateRecieved = dateRecieved;
    }
}
