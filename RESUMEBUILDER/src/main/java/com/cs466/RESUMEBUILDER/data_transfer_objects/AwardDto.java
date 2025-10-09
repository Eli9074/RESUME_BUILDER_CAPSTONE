package com.cs466.RESUMEBUILDER.data_transfer_objects;

import jakarta.validation.constraints.Size;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public class AwardDto {

    @Size(max = 150)
    private String awardType;

    @Size(max = 150)
    private String awardDescription;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate dateReceived;

    public String getAwardType() {
        return awardType;
    }

    public void setAwardType(String awardType) {
        this.awardType = awardType;
    }

    public String getAwardDescription() {
        return awardDescription;
    }

    public void setAwardDescription(String awardDescription) {
        this.awardDescription = awardDescription;
    }

    public LocalDate getDateReceived() {
        return dateReceived;
    }

    public void setDateReceived(LocalDate dateReceived) {
        this.dateReceived = dateReceived;
    }
}
