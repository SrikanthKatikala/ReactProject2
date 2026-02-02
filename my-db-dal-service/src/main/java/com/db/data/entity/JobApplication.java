package com.db.data.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "job_applications")
@Data
public class JobApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Frontend data
    @Column(nullable = false)
    private Long jobId;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String username;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private String mobile;

    @Column(nullable = false)
    private String jobRole;

    @Column(nullable = false)
    private String userRole;

    private String additionalInfo;

    private String remarks;

    // Extra fields for entity/audit
    @Column(nullable = false)
    private String status;

    @Column(name = "created_by", updatable = false)
    private String createdBy;

//    @Column(name = "created_date", updatable = false)
    @Column(name = "created_date", columnDefinition = "DATETIME", updatable = false)
    private LocalDateTime createdDate;

    @Column(name = "modified_by")
    private String modifiedBy;

//    @Column(name = "modified_date")
    @Column(name = "modified_date", columnDefinition = "DATETIME")
    private LocalDateTime modifiedDate;

    // ====================
    // JPA Lifecycle Callbacks
    // ====================
    @PrePersist
    public void prePersist() {
        this.createdDate = LocalDateTime.now();
        this.modifiedDate = LocalDateTime.now();
        // You can set createdBy & modifiedBy from some context or default
        if (this.createdBy == null) {
            this.createdBy = this.username; // or any default user
        }
    }

    @PreUpdate
    public void preUpdate() {
        this.modifiedDate = LocalDateTime.now();
        // Set modifiedBy if needed
        if (this.username != null) {
            this.modifiedBy = this.username;
        }
    }
}