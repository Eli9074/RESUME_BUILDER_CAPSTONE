package com.cs466.RESUMEBUILDER.service;

import com.cs466.RESUMEBUILDER.db_tables.Resume;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.xhtmlrenderer.pdf.ITextRenderer;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

@Service
public class PdfService {

    private final SpringTemplateEngine templateEngine;

    public PdfService(SpringTemplateEngine templateEngine) {
        this.templateEngine = templateEngine;
    }
// FLYING SAUCER

//    public byte[] generatePdf(Resume resume, String templateName) throws Exception {
//        // Render Thymeleaf template to XHTML
//        Context context = new Context();
//        context.setVariable("resume", resume);
//        String htmlContent = templateEngine.process(templateName, context);
//
//        // Flying Saucer
//        ITextRenderer renderer = new ITextRenderer();
//        renderer.setDocumentFromString(htmlContent);
//        renderer.layout();
//
//        try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
//            renderer.createPDF(baos);
//            return baos.toByteArray();
//        }
//    }

//    WKHTMLTOPDF

//    public byte[] generatePdf(Resume resume, String templateName) throws Exception {
//        // Render Thymeleaf template to HTML
//        Context context = new Context();
//        context.setVariable("resume", resume);
//        String htmlContent = templateEngine.process(templateName, context);
//
//        // Use wkhtmltopdf via ProcessBuilder
//        ProcessBuilder pb = new ProcessBuilder(
//                "wkhtmltopdf",      // path to binary
//                "--quiet",          // suppress logs
//                "-",                // read HTML from stdin
//                "-"                 // output PDF to stdout
//        );
//
//        Process process = pb.start();
//
//        // Write HTML to wkhtmltopdf stdin
//        try (var stdin = process.getOutputStream()) {
//            stdin.write(htmlContent.getBytes());
//            stdin.flush();
//        }
//
//        // Read PDF bytes from stdout
//        try (ByteArrayOutputStream baos = new ByteArrayOutputStream();
//             var stdout = process.getInputStream()) {
//            byte[] buffer = new byte[8192];
//            int len;
//            while ((len = stdout.read(buffer)) != -1) {
//                baos.write(buffer, 0, len);
//            }
//            int exitCode = process.waitFor();
//            if (exitCode != 0) {
//                throw new RuntimeException("wkhtmltopdf failed with exit code " + exitCode);
//            }
//            return baos.toByteArray();
//        }
//    }

    public byte[] generatePdf(Resume resume, String templateName) throws Exception {
        // Render Thymeleaf template to HTML
        Context context = new Context();
        context.setVariable("resume", resume);
        String htmlContent = templateEngine.process(templateName, context);

        ProcessBuilder pb = new ProcessBuilder(
                "node",
                "src\\main\\resources\\static\\js\\generatePdf.js"
        );
        pb.redirectErrorStream(true); // merge stderr into stdout

        Process process = pb.start();

// READ ANY IMMEDIATE ERRORS FROM NODE
        BufferedReader reader = new BufferedReader(
                new InputStreamReader(process.getInputStream())
        );

// Read initial output (helpful for diagnosing path issues)
//        StringBuilder sb = new StringBuilder();
//        String line;
//        while ((line = reader.readLine()) != null) {
//            System.out.println("NODE> " + line);
//            sb.append(line).append("\n");
//        }

        // write HTML to stdin
        try (var stdin = process.getOutputStream()) {
            stdin.write(htmlContent.getBytes(StandardCharsets.UTF_8));
            stdin.flush();
            stdin.close();
        }

        // read PDF bytes from stdout
        try (ByteArrayOutputStream baos = new ByteArrayOutputStream();
             var stdout = process.getInputStream()) {

            byte[] buffer = new byte[8192];
            int len;
            while ((len = stdout.read(buffer)) != -1) {
                baos.write(buffer, 0, len);
            }

            int exitCode = process.waitFor();
            if (exitCode != 0) {
                String errorMsg = baos.toString(StandardCharsets.UTF_8);
                throw new RuntimeException("Playwright PDF generation failed (exit code " + exitCode + "): " + errorMsg);
            }

            return baos.toByteArray();
        }
    }

}
