package com.db.data.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "job_vacancy")
@Data
public class JobVacancy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "job_id")
    private String jobId;

    private String practice;

    @Column(name = "job_role")
    private String jobRole;

    private String band;

    @Column(name = "primary_location")
    private String primaryLocation;

    private String status;

    @Column(name = "created_by")
    private String createdBy;

//    @Column(name = "created_date", updatable = false)
    @Column(name = "created_date", columnDefinition = "DATETIME", updatable = false)
    private LocalDateTime createdDate;

    @Column(name = "modified_by")
    private String modifiedBy;

//    @Column(name = "modified_date")
    @Column(name = "modified_date", columnDefinition = "DATETIME")
    private LocalDateTime modifiedDate;

    @PrePersist
    protected void onCreate() {
        createdDate = LocalDateTime.now();
        modifiedDate = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        modifiedDate = LocalDateTime.now();
    }

}

