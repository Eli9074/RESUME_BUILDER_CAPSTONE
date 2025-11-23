package com.example.resumegenerator.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ResumeModelTest {

    @Test
    public void testResumeSettersAndGetters() {
        Resume r = new Resume();

        r.setFullName("Test Name");
        r.setEmail("test@example.com");
        r.setPhone("123-456-7890");
        r.setAddress("Some Address");
        r.setSummary("Test summary");
        r.setEducation("Test education");
        r.setExperience("Test experience");
        r.setSkills("Java, Spring");
        r.setCertifications("Test certification");

        assertEquals("Test Name", r.getFullName());
        assertEquals("test@example.com", r.getEmail());
        assertEquals("123-456-7890", r.getPhone());
        assertEquals("Some Address", r.getAddress());
        assertEquals("Test summary", r.getSummary());
        assertEquals("Test education", r.getEducation());
        assertEquals("Test experience", r.getExperience());
        assertEquals("Java, Spring", r.getSkills());
        assertEquals("Test certification", r.getCertifications());
    }

    @Test
    public void testEmptyResumeFieldsAreNullByDefault() {
        Resume r = new Resume();

        assertNull(r.getFullName());
        assertNull(r.getEmail());
        assertNull(r.getPhone());
        assertNull(r.getAddress());
        assertNull(r.getSummary());
        assertNull(r.getEducation());
        assertNull(r.getExperience());
        assertNull(r.getSkills());
        assertNull(r.getCertifications());
    }
}
