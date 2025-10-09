package com.cs466.RESUMEBUILDER.data_transfer_objects;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class JobResponsibilityDto {

    @NotNull
    private Long jobId; // References the Job this responsibility belongs to

    @NotBlank
    @Size(max = 150)
    private String description;

    public Long getJobId() {
        return jobId;
    }

    public void setJobId(Long jobId) {
        this.jobId = jobId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
