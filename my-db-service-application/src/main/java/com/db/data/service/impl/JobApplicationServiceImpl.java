package com.db.data.service.impl;

import com.db.data.dto.JobVacancyDto;
import com.db.data.entity.JobApplication;
import com.db.data.exception.ErrorEnum;
import com.db.data.exception.JobApplicationException;
import com.db.data.repository.JobApplicationRepository;
import com.db.data.repository.JobVacancyRepository;
import com.db.data.request.JobApplyReq;
import com.db.data.request.JobByUserReq;
import com.db.data.request.JobDeleteReq;
import com.db.data.response.JobApplyResp;
import com.db.data.response.JobDeleteResp;
import com.db.data.service.JobApplicationService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import static java.util.stream.Collectors.toList;

@Slf4j
@Service
@AllArgsConstructor
public class JobApplicationServiceImpl implements JobApplicationService {

    private final JobApplicationRepository applicationRepo;
    private final JobVacancyRepository vacancyRepository;

    @Override
    public Mono<List<JobVacancyDto>> getJobApplicationByUserId(JobByUserReq userReq) {

        return Mono.fromSupplier(() -> {
            List<JobApplication> jobAplsListByUserId = applicationRepo.findByUserId(userReq.getUserId());
            log.info("applied jobs list : {}", jobAplsListByUserId);
            if (jobAplsListByUserId.isEmpty()) {
                return List.of();
            }
            Map<String, String> jobUserMap = jobAplsListByUserId.stream().collect(Collectors.toMap(job -> job.getJobId().toString(), job -> job.getUserRole()));
            return vacancyRepository.findAll().stream().filter(resp -> jobUserMap.keySet().contains(resp.getJobId()))
                    .map(data -> {
                        log.info("check data: {}", data);
                        return JobVacancyDto.builder()
                                .jobId(data.getJobId())
                                .jobRole(data.getJobRole())
                                .userRole(jobUserMap.get(data.getJobId()))
                                .band(data.getBand())
                                .primaryLocation(data.getPrimaryLocation())
                                .practice(data.getPractice())
                                .status(data.getStatus())
                                .build();
                    }).collect(toList());
        });
    }

    @Override
    public Mono<JobApplyResp> applyJob(JobApplyReq jobApplyReq) {

        return Mono.fromSupplier(() -> {
            JobApplication jobApplication = new JobApplication();
            jobApplication.setJobRole(jobApplyReq.getJobRole());
            jobApplication.setJobId(jobApplyReq.getJobId());
            jobApplication.setEmail(jobApplyReq.getEmail());
            jobApplication.setMobile(jobApplyReq.getMobile());
            jobApplication.setUsername(jobApplyReq.getUsername());
            jobApplication.setUserId(jobApplyReq.getUserId());
            jobApplication.setUserRole(jobApplyReq.getUserRole());
            jobApplication.setAdditionalInfo(jobApplication.getAdditionalInfo());
            jobApplication.setName(jobApplyReq.getName());
            jobApplication.setRemarks(jobApplication.getRemarks());

            if (jobApplyReq.getStatus() == null || jobApplyReq.getStatus().isBlank()) {
                jobApplication.setStatus("ACTIVE");
            } else {
                jobApplication.setStatus(jobApplyReq.getStatus().toUpperCase());
            }
            applicationRepo.save(jobApplication);
            return JobApplyResp.builder().status("SUCCESS")
                    .message("User successfully applied to the job")
                    .responseCode("200").build();
        });
    }

    @Override
    public Mono<JobDeleteResp> deleteJobForUser(JobDeleteReq jobDeleteReq) {
        log.info("user id: {},job id: {}", jobDeleteReq.getUserId(), jobDeleteReq.getJobId());
        return Mono.fromSupplier(() -> {
            Optional<JobApplication> application = applicationRepo.findByJobIdAndUserId(jobDeleteReq.getJobId(), jobDeleteReq.getUserId());
            if (application.isEmpty()) {
              throw new JobApplicationException(ErrorEnum.NO_APPL_FOUND_FOR_USER);
            }
            applicationRepo.delete(application.get());
            return JobDeleteResp.builder()
                    .message("Application Deleted Successful")
                    .responseCode("200")
                    .build();
        });
    }
}
