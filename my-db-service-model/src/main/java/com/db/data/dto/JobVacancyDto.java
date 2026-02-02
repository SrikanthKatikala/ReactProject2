package com.db.data.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class JobVacancyDto {

    private Long id;
    private String jobId;
    private String practice;
    private String jobRole;
    private String userRole;
    private String band;
    private String primaryLocation;
    private String status;

}
