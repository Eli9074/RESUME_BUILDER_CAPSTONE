package com.cs466.RESUMEBUILDER.controller;

import com.cs466.RESUMEBUILDER.db_tables.Resume;
import com.cs466.RESUMEBUILDER.service.PdfService;
import com.cs466.RESUMEBUILDER.service.ResumeService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.security.Principal;

@Controller
@RequestMapping("/template")
public class TemplateController {

    private final PdfService pdfService;
    private final ResumeService resumeService;


    public TemplateController(ResumeService resumeService, PdfService pdfService) {
        this.resumeService = resumeService;
        this.pdfService = pdfService;

    }
    /*
     ==========================================================
     ==                                                     ==
     ==           This is all for PDF templates            ==
     ==                                                     ==
     ==========================================================
    */

    @GetMapping("/select/{resumeId}")
    public String selectTemplate(@PathVariable Long resumeId, Model model, Principal principal) {
        model.addAttribute("resumeId", resumeId);
        System.out.println("ResumeId = " + resumeId);
        return "select_template";
    }

    /// Preview page
    @GetMapping("/generate/{resumeId}/{templateName}")
    public String generatePdfPreview(
            @PathVariable Long resumeId,
            @PathVariable String templateName,
            Model model,
            Principal principal
    ) {
        model.addAttribute("resumeId", resumeId);
        model.addAttribute("templateName", templateName);

        // The preview page will embed the PDF via an <iframe>
        return "preview_pdf";
    }

    @GetMapping("/test/{resumeId}/{templateName}")
    public String test(
            @PathVariable Long resumeId,
            @PathVariable String templateName,
            Model model,
            Principal principal
    ) {
        Resume resume = resumeService.getResumeForUser(resumeId, principal.getName());
        model.addAttribute("resume", resume);   // <-- add this!
        model.addAttribute("resumeId", resumeId);
        model.addAttribute("templateName", templateName);

        return templateName;
    }

    @GetMapping("/pdf/{resumeId}/{templateName}")
    public ResponseEntity<byte[]> getResumePdf(
            @PathVariable Long resumeId,
            @PathVariable String templateName,
            Principal principal) {

        try {
            // Fetch the Resume from the DB
            Resume resume = resumeService.getResumeForUser(resumeId, principal.getName());
            if (resume == null) {
                return ResponseEntity.notFound().build();
            }

            // Generate PDF bytes
            byte[] pdfBytes = pdfService.generatePdf(resume, templateName);

            // Return PDF as response
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=resume.pdf")
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(pdfBytes);

        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }


}
