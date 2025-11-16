package com.cs466.RESUMEBUILDER.controller;

import com.cs466.RESUMEBUILDER.db_tables.Resume;
import com.cs466.RESUMEBUILDER.repositories.ResumeRepository;
import com.cs466.RESUMEBUILDER.service.PdfExportService;
import com.cs466.RESUMEBUILDER.service.PdfExportService.Section;
import com.cs466.RESUMEBUILDER.service.PdfExportService.BuildResult;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.security.Principal;

@Controller
@RequestMapping("/export")
public class ExportController {

    private final ResumeRepository resumeRepository;
    private final PdfExportService pdfExportService;

    public ExportController(ResumeRepository resumeRepository, PdfExportService pdfExportService) {
        this.resumeRepository = resumeRepository;
        this.pdfExportService = pdfExportService;
    }

    @GetMapping("/resume/{id}")
    public ResponseEntity<?> exportFull(@PathVariable("id") Long id, Principal principal) {
        return doExport(id, principal, Section.FULL);
    }

    @GetMapping("/resume/{id}/{section}")
    public ResponseEntity<?> exportSection(@PathVariable("id") Long id,
                                           @PathVariable("section") String section,
                                           Principal principal) {
        Section s;
        try {
            s = Section.valueOf(section.toUpperCase());
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Unknown section: " + section + ". Use one of: full, education, jobs, skills, projects, certifications, awards, tech.");
        }
        return doExport(id, principal, s);
    }

    private ResponseEntity<?> doExport(Long id, Principal principal, Section section) {
        Resume resume = resumeRepository.findById(id).orElse(null);
        if (resume == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Resume not found");
        }
        // owner check
        if (resume.getUser() == null || resume.getUser().getUsername() == null || !resume.getUser().getUsername().equals(principal.getName())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("You do not have access to this resume");
        }

        BuildResult result = pdfExportService.exportResume(resume, section);
        if (!result.success || result.pdfBytes == null) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .contentType(MediaType.TEXT_PLAIN)
                    .body(result.logs != null ? result.logs : "Failed to build PDF");
        }

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + result.filename + "\"")
                .contentType(MediaType.APPLICATION_PDF)
                .body(result.pdfBytes);
    }
}
