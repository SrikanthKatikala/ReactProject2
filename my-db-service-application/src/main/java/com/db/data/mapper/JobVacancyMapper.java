package com.db.data.mapper;

import com.db.data.dto.JobVacancyDto;
import com.db.data.entity.JobVacancy;
import com.db.data.request.JobVacancyReq;

public class JobVacancyMapper {

    private JobVacancyMapper(){}

    public static JobVacancy dtoToEntity(JobVacancyDto dto, JobVacancy entity){
        entity.setJobId(dto.getJobId());
        entity.setBand(dto.getBand());
        entity.setJobRole(dto.getJobRole());
        entity.setStatus(dto.getStatus());
        entity.setPractice(dto.getPractice());
        entity.setPrimaryLocation(dto.getPrimaryLocation());
        return entity;
    }

    public static JobVacancyDto entityToDto(JobVacancy entity, JobVacancyDto dto){
        dto.setId(entity.getId());
        dto.setJobId(entity.getJobId());
        dto.setBand(entity.getBand());
        dto.setJobRole(entity.getJobRole());
        dto.setStatus(entity.getStatus());
        dto.setPractice(entity.getPractice());
        dto.setPrimaryLocation(entity.getPrimaryLocation());
        return dto;
    }

    public static JobVacancy addReqToEntity(JobVacancyReq dto, JobVacancy entity){
        entity.setJobId(dto.getJobId());
        entity.setBand(dto.getBand());
        entity.setJobRole(dto.getJobRole());
        entity.setStatus(dto.getStatus());
        entity.setPractice(dto.getPractice());
        entity.setPrimaryLocation(dto.getPrimaryLocation());
        return entity;
    }


}
