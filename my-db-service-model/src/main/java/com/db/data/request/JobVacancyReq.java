package com.db.data.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class JobVacancyReq {

    @NotBlank(message = ("Must not be null or empty"))
    @Pattern(regexp = "^\\d{6}$", message = "Must be exactly 6 digits")
    private String jobId;
    @NotBlank
    private String practice;
    @NotBlank
    private String jobRole;
    @NotBlank
    private String band;
    @NotBlank
    private String primaryLocation;
    private String status;
}
