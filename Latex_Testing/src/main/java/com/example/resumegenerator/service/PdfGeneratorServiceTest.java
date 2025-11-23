package com.example.resumegenerator;

import com.example.resumegenerator.model.Resume;
import com.example.resumegenerator.service.PdfGeneratorService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PdfGeneratorServiceTest {

    private final PdfGeneratorService pdfService = new PdfGeneratorService();

    @Test
    public void testPdfGenerationSuccess() throws Exception {
        Resume resume = new Resume();
        resume.setFullName("TestName");
        resume.setEmail("TestName@example.com");
        resume.setPhone("123-456-7890");
        resume.setAddress("UWEC, Eau Claire, WI");
        resume.setSummary("A motivated CS student.");
        resume.setEducation("University of Wisconsin–Eau Claire");
        resume.setExperience("Software Developer Intern.");
        resume.setSkills("Java, Spring Boot, SQL");
        resume.setCertifications("AWS Cloud Practitioner");

        byte[] pdf = pdfService.generatePdf(resume);

        assertNotNull(pdf);
        assertTrue(pdf.length > 0, "PDF should not be empty");
    }

    @Test
    public void testPdfGenerationWithEmptyFields() throws Exception {
        Resume resume = new Resume(); 

        byte[] pdf = pdfService.generatePdf(resume);

        assertNotNull(pdf);
        assertTrue(pdf.length > 0);
    }
   @Test
   public void testPdfGenerationWithNullResume() {
     assertThrows(Exception.class, () -> {
        pdfService.generatePdf(null);
       });
   }
 
    @Test
    public void testLatexCompilationFailure() {
        Resume resume = new Resume();
        resume.setFullName("TestName");

        try {
            System.setProperty("latex.command", "nonexistent-command");
            assertThrows(Exception.class, () -> pdfService.generatePdf(resume));
        } finally {
            System.clearProperty("latex.command");
        }
    }
}
