package com.example.resumegenerator.service;

import com.example.resumegenerator.model.Resume;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

@Service
public class PdfGeneratorService {

    public byte[] generatePdf(Resume resume) throws Exception {
        // Create a temporary directory for LaTeX files
        Path tempDir = Files.createTempDirectory("resume_");

        // Generate LaTeX content
        String latexContent = generateLatexContent(resume);

        // Write LaTeX content to file
        File latexFile = tempDir.resolve("resume.tex").toFile();
        try (FileWriter writer = new FileWriter(latexFile)) {
            writer.write(latexContent);
        }

        // Compile LaTeX to PDF using pdflatex
        ProcessBuilder pb = new ProcessBuilder("pdflatex", "-interaction=nonstopmode", latexFile.getName());
        pb.directory(tempDir.toFile());
        Process process = pb.start();
        process.waitFor();

        // Read the generated PDF
        Path pdfPath = tempDir.resolve("resume.pdf");
        byte[] pdfContent = Files.readAllBytes(pdfPath);

        // Clean up temporary files
        cleanupTempFiles(tempDir);

        return pdfContent;
    }

    private String generateLatexContent(Resume resume) {
        return "\\documentclass[11pt,a4paper]{article}\n" +
                "\\usepackage[utf8]{inputenc}\n" +
                "\\usepackage[margin=1in]{geometry}\n" +
                "\\usepackage{hyperref}\n" +
                "\\begin{document}\n\n" +
                "\\begin{center}\n" +
                "    {\\Large\\textbf{" + escape(resume.getFullName()) + "}}\\\\\n" +
                "    " + escape(resume.getEmail()) + " | " + escape(resume.getPhone()) + "\\\\\n" +
                "    " + escape(resume.getAddress()) + "\n" +
                "\\end{center}\n\n" +
                "\\section*{Professional Summary}\n" +
                escape(resume.getSummary()) + "\n\n" +
                "\\section*{Education}\n" +
                escape(resume.getEducation()) + "\n\n" +
                "\\section*{Experience}\n" +
                escape(resume.getExperience()) + "\n\n" +
                "\\section*{Skills}\n" +
                escape(resume.getSkills()) + "\n\n" +
                "\\section*{Certifications}\n" +
                escape(resume.getCertifications()) + "\n\n" +
                "\\end{document}";
    }

    private String escape(String text) {
        if (text == null)
            return "";
        return text.replace("&", "\\&")
                .replace("%", "\\%")
                .replace("$", "\\$")
                .replace("#", "\\#")
                .replace("_", "\\_")
                .replace("{", "\\{")
                .replace("}", "\\}")
                .replace("~", "\\textasciitilde{}")
                .replace("^", "\\textasciicircum{}");
    }

    private void cleanupTempFiles(Path tempDir) {
        try {
            Files.walk(tempDir)
                    .sorted((a, b) -> b.compareTo(a))
                    .map(Path::toFile)
                    .forEach(File::delete);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}