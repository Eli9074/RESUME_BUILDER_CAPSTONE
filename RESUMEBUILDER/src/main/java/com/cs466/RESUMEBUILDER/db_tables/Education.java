package com.cs466.RESUMEBUILDER.db_tables;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.OffsetDateTime;

@Entity
@Table(
        name = "education",
        //These indexes help look up only education for a specific user faster
        indexes = {
                @Index(name = "ix_education_user_id", columnList = "user_id")
        },
        //This makes sure you a user cant put in the same education entry twice
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "ux_edu_user_school_degree_start",
                        columnNames = {"user_id", "school_name", "degree", "start_date"}
                )
        }
)
public class Education {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false, foreignKey = @ForeignKey(name = "fk_education_user"))
    private AppUser user;

    @NotBlank
    @Size(max = 150)
    @Column(name = "school_name", nullable = false, length = 150)
    private String schoolName;

    @Size(max = 150)
    @Column(name = "degree", length = 150)
    private String degree;

    @Size(max = 150)
    @Column(name = "field_of_study", length = 150)
    private String fieldOfStudy;

    @Column(name = "location", length = 150)
    private String location;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @Size(max = 2000)
    @Column(name = "description", length = 2000)
    private String description;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private OffsetDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private OffsetDateTime updatedAt;

}
