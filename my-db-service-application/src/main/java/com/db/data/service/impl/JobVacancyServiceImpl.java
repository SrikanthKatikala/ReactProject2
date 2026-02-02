package com.db.data.service.impl;

import com.db.data.dto.JobVacancyDto;
import com.db.data.entity.JobVacancy;
import com.db.data.exception.ErrorEnum;
import com.db.data.exception.JobVacancyException;
import com.db.data.mapper.JobVacancyMapper;
import com.db.data.repository.JobVacancyRepository;
import com.db.data.request.JobVacancyReq;
import com.db.data.request.JobVcnyIdReq;
import com.db.data.response.JobVacancyResp;
import com.db.data.response.JobVcnyIdResp;
import com.db.data.service.JobVacancyService;
import com.db.data.utils.UtilFunctions;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@AllArgsConstructor
public class JobVacancyServiceImpl implements JobVacancyService {

    private final JobVacancyRepository repository;

    @Override
    public Mono<JobVacancyResp> addJobVacancy(JobVacancyReq jobVacancyReq) {
        log.info("job vacancy req : {}", jobVacancyReq);
       return Mono.fromSupplier(() -> {
           Optional<JobVacancy> optJobId = repository.findByJobId(jobVacancyReq.getJobId());

           if (optJobId.isPresent()){
               throw new JobVacancyException(ErrorEnum.JOB_ID_ALREADY_EXISTS);
           }
           if (!UtilFunctions.getIndianCities().contains(jobVacancyReq.getPrimaryLocation().trim().toUpperCase())){
               throw new JobVacancyException(ErrorEnum.NO_CITY_FOUND);
           }

           JobVacancy jobVacancy = JobVacancyMapper.addReqToEntity(jobVacancyReq, new JobVacancy());
           jobVacancy.setCreatedBy("ADMIN");
           if (jobVacancy.getStatus() == null || jobVacancy.getStatus().isBlank()){
               jobVacancy.setStatus("ACTIVE");
           }else {
               jobVacancy.setStatus(jobVacancy.getStatus().toUpperCase());
           }

           repository.save(jobVacancy);
           log.info("job vacancy added successfully : {}",jobVacancy);

           return JobVacancyResp.builder()
                   .message("Job vacancy added successfully")
                   .responseCode("200")
                   .status("Success")
                   .build();
       });
    }

    @Override
    public Mono<List<JobVacancy>> getAllJobVacancies() {
        return Mono.fromSupplier(repository::findAll);
    }




    @Override
    public Mono<JobVacancyDto> updateJobVacancy(JobVacancyDto jobVacancyDto) {

        return Mono.fromSupplier(() -> {
            Optional<JobVacancy> optJobId = repository.findByJobId(jobVacancyDto.getJobId());
            if (optJobId.isEmpty()){
                throw new JobVacancyException(ErrorEnum.NO_JOB_VACANCY_FOUND);
            }

            JobVacancy jobVacancy = JobVacancyMapper.dtoToEntity(jobVacancyDto, optJobId.get());
            jobVacancy.setModifiedDate(LocalDateTime.now());
            jobVacancy.setModifiedBy("ADMIN");
            repository.save(jobVacancy);

            return JobVacancyMapper.entityToDto(jobVacancy, new JobVacancyDto());
        });
    }

    @Override
    public Mono<JobVcnyIdResp> inactiveJobVacancy(JobVcnyIdReq idReq) {
        return Mono.fromSupplier(() -> {
            Optional<JobVacancy> optJobId = repository.findByJobId(idReq.getJobId());
            if (optJobId.isEmpty()){
                throw new JobVacancyException(ErrorEnum.NO_JOB_VACANCY_FOUND);
            }

            JobVacancy jobVacancy =  optJobId.get();
            jobVacancy.setStatus("INACTIVE");
            jobVacancy.setModifiedDate(LocalDateTime.now());
            jobVacancy.setModifiedBy("ADMIN");
            repository.save(jobVacancy);

            return JobVcnyIdResp.builder()
                    .message("Job vacancy inactivated successfully")
                    .responseCode("200")
                    .status("SUCCESS")
                    .build();
        });
    }

    @Override
    public Mono<JobVcnyIdResp> activeJobVacancy(JobVcnyIdReq idReq) {
        return Mono.fromSupplier(() -> {
            Optional<JobVacancy> optJobId = repository.findByJobId(idReq.getJobId());
            if (optJobId.isEmpty()){
                throw new JobVacancyException(ErrorEnum.NO_JOB_VACANCY_FOUND);
            }

            JobVacancy jobVacancy =  optJobId.get();
            jobVacancy.setStatus("ACTIVE");
            jobVacancy.setModifiedDate(LocalDateTime.now());
            jobVacancy.setModifiedBy("ADMIN");
            repository.save(jobVacancy);

            return JobVcnyIdResp.builder()
                    .message("Job Vacancy Activated Successfully")
                    .responseCode("200")
                    .status("SUCCESS")
                    .build();
        });
    }


    @Override
    public Mono<JobVcnyIdResp> deleteJob(JobVcnyIdReq idReq) {
        return Mono.fromSupplier(() -> {
            Optional<JobVacancy> optJobId = repository.findByJobId(idReq.getJobId());
            if (optJobId.isEmpty()){
                throw new JobVacancyException(ErrorEnum.NO_JOB_VACANCY_FOUND);
            }

            JobVacancy jobVacancy = optJobId.get();
            repository.delete(jobVacancy);

            return JobVcnyIdResp.builder()
                    .message("Job vacancy deleted successfully")
                    .responseCode("200")
                    .status("SUCCESS")
                    .build();
        });
    }


}
