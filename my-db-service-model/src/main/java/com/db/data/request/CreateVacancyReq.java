package com.db.data.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateVacancyReq {

    private String jobId;
    private String practice;
    private String jobRole;
    private String band;
    private String primaryLocation;

}
