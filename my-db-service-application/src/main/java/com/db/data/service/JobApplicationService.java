package com.db.data.service;

import com.db.data.dto.JobApplicationDto;
import com.db.data.dto.JobVacancyDto;
import com.db.data.request.JobApplyReq;
import com.db.data.request.JobByUserReq;
import com.db.data.request.JobDeleteReq;
import com.db.data.response.JobApplyResp;
import com.db.data.response.JobDeleteResp;
import reactor.core.publisher.Mono;

import java.util.List;

public interface JobApplicationService {

    Mono<List<JobVacancyDto>> getJobApplicationByUserId(JobByUserReq userReq);

    Mono<JobApplyResp> applyJob(JobApplyReq jobApplyReq);

    Mono<JobDeleteResp> deleteJobForUser(JobDeleteReq jobDeleteReq);
}
