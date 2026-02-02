package com.db.data.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ErrorEnum {

    NO_APPLICATION_FOUND("400", "ERR_001", "Failure", "No Application Found"),
    JOB_ID_ALREADY_EXISTS("409", "ERR_002", "Failure", "Job Id already exists"),
    NO_CITY_FOUND("409", "ERR_003", "Failure", "Invalid City or No City found"),
    NO_JOB_VACANCY_FOUND("400", "ERR_004", "Failure", "Job vacancy not found with the job Id"),
    NO_APPL_FOUND_FOR_USER("400", "ERR_005", "Failure", "No Application Found For the User"),
    TECHNICAL_ERROR("400", "", "", "");

    private final String httpCode;
    private final String code;
    private final String title;
    private final String message;


    @Override
    public String toString() {
        return code + " : " + title + " : " + message;
    }

}
