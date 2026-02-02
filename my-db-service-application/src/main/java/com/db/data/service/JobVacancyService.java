package com.db.data.service;

import com.db.data.dto.JobVacancyDto;
import com.db.data.entity.JobVacancy;
import com.db.data.request.JobVacancyReq;
import com.db.data.request.JobVcnyIdReq;
import com.db.data.response.JobVacancyResp;
import com.db.data.response.JobVcnyIdResp;
import reactor.core.publisher.Mono;

import java.util.List;

public interface JobVacancyService {

    Mono<JobVacancyResp> addJobVacancy(JobVacancyReq jobVacancyReq);

    Mono<List<JobVacancy>> getAllJobVacancies();

    Mono<JobVacancyDto> updateJobVacancy(JobVacancyDto jobVacancyDto);

    Mono<JobVcnyIdResp> inactiveJobVacancy(JobVcnyIdReq idReq);

    Mono<JobVcnyIdResp> activeJobVacancy(JobVcnyIdReq idReq);

    Mono<JobVcnyIdResp> deleteJob(JobVcnyIdReq idReq);
}
