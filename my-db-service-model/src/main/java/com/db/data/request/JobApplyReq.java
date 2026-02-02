package com.db.data.request;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class JobApplyReq {

    @NotNull
    private Long jobId;

    @NotNull
    private Long userId;

    @NotBlank
    private String name;

    @NotBlank
    private String username;

    @NotBlank
    private String email;

    @NotBlank
    private String mobile;

    @NotBlank
    private String userRole;

    @NotBlank
    private String jobRole;

    private String additionalInfo;

    private String remarks;

    private String status;
}
