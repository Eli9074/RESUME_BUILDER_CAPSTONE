package com.cs466.RESUMEBUILDER.data_transfer_objects;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class TechProficiencyDto {

    @NotBlank
    @Size(max = 150)
    private String language;

    @Size(max = 150)
    private String description;

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
