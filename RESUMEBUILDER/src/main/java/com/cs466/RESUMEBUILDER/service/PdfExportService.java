package com.cs466.RESUMEBUILDER.service;

import com.cs466.RESUMEBUILDER.db_tables.*;
import org.springframework.stereotype.Service;

import java.io.*;
import java.nio.file.Files;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

@Service
public class PdfExportService {

    public enum Section {
        FULL,
        EDUCATION,
        JOBS,
        SKILLS,
        PROJECTS,
        CERTIFICATIONS,
        AWARDS,
        TECH
    }

    public static class BuildResult {
        public final boolean success;
        public final String filename;
        public final byte[] pdfBytes;
        public final String logs;

        public BuildResult(boolean success, String filename, byte[] pdfBytes, String logs) {
            this.success = success;
            this.filename = filename;
            this.pdfBytes = pdfBytes;
            this.logs = logs;
        }
    }

    public BuildResult exportResume(Resume resume, Section section) {
        String title = resume.getTitle() != null ? resume.getTitle() : ("Resume-" + resume.getId());
        String latex = switch (section) {
            case FULL -> buildFullLatex(resume, title);
            case EDUCATION -> buildEducationLatex(resume.getEducations(), title);
            case JOBS -> buildJobsLatex(resume.getJobs(), title);
            case SKILLS -> buildSkillsLatex(resume.getHardSkills(), resume.getSoftSkills(), title);
            case PROJECTS -> buildProjectsLatex(resume.getProjects(), title);
            case CERTIFICATIONS -> buildCertsLatex(resume.getCertifications(), title);
            case AWARDS -> buildAwardsLatex(resume.getAwards(), title);
            case TECH -> buildTechLatex(resume.getTechProficiencies(), title);
        };

        String safeBase = title.replaceAll("[^a-zA-Z0-9-_]", "_");
        String outName = switch (section) {
            case FULL -> safeBase + "_full.pdf";
            case EDUCATION -> safeBase + "_education.pdf";
            case JOBS -> safeBase + "_jobs.pdf";
            case SKILLS -> safeBase + "_skills.pdf";
            case PROJECTS -> safeBase + "_projects.pdf";
            case CERTIFICATIONS -> safeBase + "_certifications.pdf";
            case AWARDS -> safeBase + "_awards.pdf";
            case TECH -> safeBase + "_tech.pdf";
        };

        try {
            return compilePdf(latex, outName);
        } catch (Exception e) {
            return new BuildResult(false, outName, null, "Exception during pdflatex: " + e.getMessage());
        }
    }

    private BuildResult compilePdf(String latex, String outName) throws IOException, InterruptedException {
        File workDir = Files.createTempDirectory("resume_export_").toFile();
        File texFile = new File(workDir, "doc.tex");
        Files.writeString(texFile.toPath(), latex);

        ProcessBuilder pb = new ProcessBuilder("pdflatex", "-interaction=nonstopmode", "doc.tex");
        pb.directory(workDir);
        pb.redirectErrorStream(true);
        Process p = pb.start();

        String logs;
        try (BufferedReader r = new BufferedReader(new InputStreamReader(p.getInputStream()))) {
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = r.readLine()) != null) sb.append(line).append('\n');
            logs = sb.toString();
        }

        boolean finished = p.waitFor(40, TimeUnit.SECONDS);
        File pdfFile = new File(workDir, "doc.pdf");
        if (!finished || p.exitValue() != 0 || !pdfFile.exists()) {
            return new BuildResult(false, outName, null, logs);
        }
        byte[] bytes = Files.readAllBytes(pdfFile.toPath());
        return new BuildResult(true, outName, bytes, logs);
    }

    private String preamble(String title) {
        return "\\documentclass{article}\n" +
                "\\usepackage[margin=1in]{geometry}\n" +
                "\\usepackage[T1]{fontenc}\n" +
                "\\usepackage{lmodern}\n" +
                "\\title{" + esc(title) + "}\n" +
                "\\begin{document}\n\\maketitle\n";
    }

    private String endDoc() { return "\\end{document}\n"; }

    private String buildFullLatex(Resume r, String title) {
        StringBuilder sb = new StringBuilder();
        sb.append(preamble(title));
        sb.append(section("Education")).append(itemsEducation(r.getEducations()));
        sb.append(section("Jobs")).append(itemsJobs(r.getJobs()));
        sb.append(section("Skills")).append(itemsSkills(r.getHardSkills(), r.getSoftSkills()));
        sb.append(section("Projects")).append(itemsProjects(r.getProjects()));
        sb.append(section("Certifications")).append(itemsCerts(r.getCertifications()));
        sb.append(section("Awards")).append(itemsAwards(r.getAwards()));
        sb.append(section("Tech Proficiency")).append(itemsTech(r.getTechProficiencies()));
        sb.append(endDoc());
        return sb.toString();
    }

    private String buildEducationLatex(Set<Education> list, String title) {
        return preamble(title + " – Education") + itemsEducation(list) + endDoc();
    }
    private String buildJobsLatex(Set<Job> list, String title) {
        return preamble(title + " – Jobs") + itemsJobs(list) + endDoc();
    }
    private String buildSkillsLatex(Set<HardSkill> hard, Set<SoftSkill> soft, String title) {
        return preamble(title + " – Skills") + itemsSkills(hard, soft) + endDoc();
    }
    private String buildProjectsLatex(Set<Project> list, String title) {
        return preamble(title + " – Projects") + itemsProjects(list) + endDoc();
    }
    private String buildCertsLatex(Set<Certification> list, String title) {
        return preamble(title + " – Certifications") + itemsCerts(list) + endDoc();
    }
    private String buildAwardsLatex(Set<Award> list, String title) {
        return preamble(title + " – Awards") + itemsAwards(list) + endDoc();
    }
    private String buildTechLatex(Set<TechProficiency> list, String title) {
        return preamble(title + " – Tech Proficiency") + itemsTech(list) + endDoc();
    }

    private String section(String name) { return "\\section*{" + esc(name) + "}\n"; }

    private String itemsEducation(Set<Education> list) {
        if (list == null || list.isEmpty()) return text("No education entries.");
        StringBuilder sb = new StringBuilder("\\begin{itemize}\n");
        for (Education e : list) {
            sb.append("  \\item ").append(esc(nullToEmpty(e.getDegree()))).append(" ");
            if (e.getFieldOfStudy() != null) sb.append("(\\textit{").append(esc(e.getFieldOfStudy())).append("}) ");
            if (e.getSchoolName() != null) sb.append("-- ").append(esc(e.getSchoolName())).append(" ");
            sb.append("\\\\\n");
        }
        sb.append("\\end{itemize}\n");
        return sb.toString();
    }

    private String itemsJobs(Set<Job> list) {
        if (list == null || list.isEmpty()) return text("No job entries.");
        StringBuilder sb = new StringBuilder("\\begin{itemize}\n");
        for (Job j : list) {
            sb.append("  \\item ").append(esc(nullToEmpty(j.getJobTitle())));
            if (j.getCompanyName() != null) sb.append(" at ").append(esc(j.getCompanyName()));
            sb.append("\\\\\n");
            if (j.getResponsibilities() != null && !j.getResponsibilities().isEmpty()) {
                sb.append("  \\begin{itemize}\n");
                j.getResponsibilities().forEach(r -> {
                    sb.append("    \\item ").append(esc(nullToEmpty(r.getDescription()))).append("\n");
                });
                sb.append("  \\end{itemize}\n");
            }
        }
        sb.append("\\end{itemize}\n");
        return sb.toString();
    }

    private String itemsSkills(Set<HardSkill> hard, Set<SoftSkill> soft) {
        boolean empty = (hard == null || hard.isEmpty()) && (soft == null || soft.isEmpty());
        if (empty) return text("No skills.");
        StringBuilder sb = new StringBuilder();
        if (hard != null && !hard.isEmpty()) {
            sb.append("\\textbf{Hard Skills}: ");
            sb.append(joinDescriptions(hard.stream().map(HardSkill::getDescription).toList())).append("\\\\\n");
        }
        if (soft != null && !soft.isEmpty()) {
            sb.append("\\textbf{Soft Skills}: ");
            sb.append(joinDescriptions(soft.stream().map(SoftSkill::getDescription).toList())).append("\\\\\n");
        }
        return sb.toString();
    }

    private String itemsProjects(Set<Project> list) {
        if (list == null || list.isEmpty()) return text("No projects.");
        StringBuilder sb = new StringBuilder("\\begin{itemize}\n");
        for (Project p : list) {
            sb.append("  \\item ").append(esc(nullToEmpty(p.getProjectName())));
            if (p.getDescription() != null) sb.append(": ").append(esc(p.getDescription()));
            sb.append("\n");
        }
        sb.append("\\end{itemize}\n");
        return sb.toString();
    }

    private String itemsCerts(Set<Certification> list) {
        if (list == null || list.isEmpty()) return text("No certifications.");
        StringBuilder sb = new StringBuilder("\\begin{itemize}\n");
        for (Certification c : list) {
            sb.append("  \\item ").append(esc(nullToEmpty(c.getDescription()))).append("\n");
        }
        sb.append("\\end{itemize}\n");
        return sb.toString();
    }

    private String itemsAwards(Set<Award> list) {
        if (list == null || list.isEmpty()) return text("No awards.");
        StringBuilder sb = new StringBuilder("\\begin{itemize}\n");
        for (Award a : list) {
            sb.append("  \\item ").append(esc(nullToEmpty(a.getAwardType())));
            if (a.getAwardDescription() != null) sb.append(": ").append(esc(a.getAwardDescription()));
            sb.append("\n");
        }
        sb.append("\\end{itemize}\n");
        return sb.toString();
    }

    private String itemsTech(Set<TechProficiency> list) {
        if (list == null || list.isEmpty()) return text("No tech proficiencies.");
        StringBuilder sb = new StringBuilder("\\begin{itemize}\n");
        for (TechProficiency t : list) {
            sb.append("  \\item ").append(esc(nullToEmpty(t.getLanguage())));
            if (t.getDescription() != null) sb.append(": ").append(esc(t.getDescription()));
            sb.append("\n");
        }
        sb.append("\\end{itemize}\n");
        return sb.toString();
    }

    private String text(String t) { return esc(t) + "\\n"; }

    private String joinDescriptions(List<String> items) {
        return esc(String.join(", ", items.stream().map(this::nullToEmpty).toList()));
    }

    private String nullToEmpty(String s) { return s == null ? "" : s; }

    private String esc(String s) {
        if (s == null) return "";
        return s
                .replace("\\", "\\textbackslash{}")
                .replace("%", "\\%")
                .replace("_", "\\_")
                .replace("#", "\\#")
                .replace("$", "\\$")
                .replace("{", "\\{")
                .replace("}", "\\}")
                .replace("&", "\\&")
                .replace("~", "\\textasciitilde{}")
                .replace("^", "\\textasciicircum{}");
    }
}
