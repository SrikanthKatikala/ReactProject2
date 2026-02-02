package com.db.data.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class JobApplicationDto {

    @NotBlank
    private Long jobId;

    @NotBlank
    private Long userId;

    @NotBlank
    private String name;

    @NotBlank
    private String username;

    @NotBlank
    private String email;

    @NotBlank
    private String mobile;

    @NotBlank
    private String userRole;

    @NotBlank
    private String jobRole;

    private String location;

    private String experience;

    private String additionalInfo;

    private String remarks;

    private String status;
}
