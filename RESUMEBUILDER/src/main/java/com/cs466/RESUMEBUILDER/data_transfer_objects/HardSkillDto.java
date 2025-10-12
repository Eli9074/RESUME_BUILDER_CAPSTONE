package com.cs466.RESUMEBUILDER.data_transfer_objects;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class HardSkillDto {

    @NotBlank
    @Size(max = 150)
    private String description;

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
