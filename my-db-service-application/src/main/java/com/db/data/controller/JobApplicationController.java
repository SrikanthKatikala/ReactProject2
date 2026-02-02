package com.db.data.controller;

import com.db.data.dto.JobVacancyDto;
import com.db.data.request.JobApplyReq;
import com.db.data.request.JobByUserReq;
import com.db.data.request.JobDeleteReq;
import com.db.data.response.JobApplyResp;
import com.db.data.response.JobDeleteResp;
import com.db.data.service.JobApplicationService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping(path = "/v1/apply")
@Slf4j
@CrossOrigin("*")
public class JobApplicationController {

    private final JobApplicationService jobApplicationService;

    @PostMapping(value = "/jobs-by-user")
    public Mono<List<JobVacancyDto>> getJobsByUser(@RequestBody @Valid JobByUserReq userReq) {
        log.info("Applied jobs by user req : {}", userReq);
        return jobApplicationService.getJobApplicationByUserId(userReq);
    }

    @PostMapping(value = "/job")
    public Mono<JobApplyResp> applyJob(@RequestBody @Valid JobApplyReq userReq) {
        log.info("job applying by user req : {}", userReq);
        return jobApplicationService.applyJob(userReq);
    }

    @PostMapping(value = "/delete/job")
    public Mono<JobDeleteResp> deleteApplication(@RequestBody JobDeleteReq jobDeleteReq) {
        return jobApplicationService.deleteJobForUser(jobDeleteReq);
    }
}
