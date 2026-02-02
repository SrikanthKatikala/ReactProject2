package com.db.data.controller;

import com.db.data.dto.JobVacancyDto;
import com.db.data.entity.JobVacancy;
import com.db.data.request.JobVacancyReq;
import com.db.data.request.JobVcnyIdReq;
import com.db.data.response.JobVacancyResp;
import com.db.data.response.JobVcnyIdResp;
import com.db.data.service.JobVacancyService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping(path = "/v1/vacancy")
@Slf4j
@CrossOrigin("*")
public class JobVacancyController {


    private final JobVacancyService service;

    @GetMapping(value = "/all-jobs")
    public Mono<List<JobVacancy>> getAllJobs() {
        return service.getAllJobVacancies();
    }

    @PostMapping(value = "/add-job")
    public Mono<JobVacancyResp> addJobVacancy(@RequestBody @Valid JobVacancyReq jobVacancyReq){
        return service.addJobVacancy(jobVacancyReq);
    }

    @PostMapping(value = "/update-job")
    public Mono<JobVacancyDto> updateJobVacancy(@RequestBody @Valid JobVacancyDto jobVacancyDto){
        return service.updateJobVacancy(jobVacancyDto);
    }

    @PostMapping(value = "/inactive-job")
    Mono<JobVcnyIdResp> inactiveJobVacancy(@RequestBody @Valid JobVcnyIdReq idReq){
        return service.inactiveJobVacancy(idReq);
    }

    @PostMapping(value = "/active-job")
    Mono<JobVcnyIdResp> activeJobVacancy(@RequestBody @Valid JobVcnyIdReq idReq){
        return service.inactiveJobVacancy(idReq);
    }

    @PostMapping(value = "/delete-job")
    public Mono<JobVcnyIdResp> deleteJob(@RequestBody @Valid JobVcnyIdReq idReq){
        return service.deleteJob(idReq);
    }

}
