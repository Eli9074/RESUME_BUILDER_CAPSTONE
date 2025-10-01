package com.cs466.RESUMEBUILDER.data_transfer_objects;

import com.cs466.RESUMEBUILDER.db_tables.ApplicationType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ResumeDto {

    @NotBlank
    private String title;

    @NotNull
    private ApplicationType applicationType;

    private Boolean includeCoverLetter = false;

    // --- getters / setters ---
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public ApplicationType getApplicationType() { return applicationType; }
    public void setApplicationType(ApplicationType applicationType) { this.applicationType = applicationType; }

    public Boolean getIncludeCoverLetter() { return includeCoverLetter; }
    public void setIncludeCoverLetter(Boolean includeCoverLetter) { this.includeCoverLetter = includeCoverLetter; }
}
