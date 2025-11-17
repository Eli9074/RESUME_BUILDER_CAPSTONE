package com.example.resumegenerator.controller;

import com.example.resumegenerator.model.Resume;
import com.example.resumegenerator.service.PdfGeneratorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.Collections;
import java.util.List;

@Controller
public class ResumeController {

    @Autowired
    private PdfGeneratorService pdfGeneratorService;

    @GetMapping("/")
    public String showForm(Model model) {
        model.addAttribute("resume", new Resume());
        return "resumeForm";
    }

    @PostMapping("/generate")
    public ResponseEntity<ByteArrayResource> generatePdf(@ModelAttribute Resume resume) {
        try {
            byte[] pdfBytes = pdfGeneratorService.generatePdf(resume);
            ByteArrayResource resource = new ByteArrayResource(pdfBytes);

            HttpHeaders headers = new HttpHeaders();
            headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=resume.pdf");

            return ResponseEntity.ok()
                    .headers(headers)
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(resource);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }
      @GetMapping("/resume/new")
    public String newResume(Model model) {
        model.addAttribute("resume", new Resume());
        return "resumeForm"; 
    }


    @GetMapping("/resume/list")
    public String listResumes(Model model) {
        List<Resume> resumes = Collections.emptyList(); 
        model.addAttribute("resumes", resumes);
        return "resumeList";   
    }
}
