package com.db.data.exception;


import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class JobApplicationException extends RuntimeException {

    private final HttpStatus statusCode;
    private final String code;
    private final String message;
    private final String title;

    public JobApplicationException(ErrorEnum errorEnum) {
        this.code = errorEnum.getCode();
        this.title = errorEnum.getTitle();
        this.message = errorEnum.getMessage();
        this.statusCode = HttpStatus.valueOf(Integer.parseInt(errorEnum.getHttpCode()));
    }

}
