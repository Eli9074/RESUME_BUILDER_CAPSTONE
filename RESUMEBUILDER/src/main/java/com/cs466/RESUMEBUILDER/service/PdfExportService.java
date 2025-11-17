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
        // A cleaner, resume-like style without exotic packages
        return String.join("\n",
                "\\documentclass[11pt]{article}",
                "\\usepackage[margin=1in]{geometry}",
                "\\usepackage[T1]{fontenc}",
                "\\usepackage{lmodern}",
                "\\usepackage{parskip}",
                "\\usepackage{titlesec}",
                "\\usepackage{enumitem}",
                "\\usepackage{xcolor}",
                "\\usepackage{hyperref}",
                "\\hypersetup{colorlinks=true,linkcolor=black,urlcolor=blue}",
                "\\pagenumbering{gobble}",
                // Section formatting: small caps + horizontal rule
                "\\titleformat{\\section}{\\large\\scshape}{}{0pt}{}[\\titlerule]",
                // Tighter itemize
                "\\setlist[itemize]{noitemsep,topsep=2pt,leftmargin=*}",
                "",
                "\\newcommand{\\resumeSection}[1]{\\section*{#1}}",
                "\\newcommand{\\entry}[2]{\\textbf{#1}\\hfill {#2}\\\\}",
                "\\newcommand{\\subentry}[1]{\\textit{#1}\\\\}",
                "\\newcommand{\\smallsep}{\\vspace{2pt}}",
                "",
                "\\begin{document}",
                headerBlock(title)
        ) + "\n";
    }

    private String endDoc() { return "\\end{document}\n"; }

    private String headerBlock(String title) {
        StringBuilder sb = new StringBuilder();
        sb.append("{\\centering\\bfseries\\Large ").append(esc(title)).append("\\par}\\vspace{2pt}\n");
        sb.append(contactLine()).append("\\vspace{6pt}\n");
        return sb.toString();
    }

    private String contactLine() {
        // Attempt to include contact information if available on the resume's owner will be done later per export
        // Here we just return an empty line; the real contact is added in build* methods using owner info when possible.
        return "";
    }

    private String buildFullLatex(Resume r, String title) {
        StringBuilder sb = new StringBuilder();
        sb.append(preamble(displayName(r))).append(ownerContact(r));
        sb.append(section("Summary")).append(summaryFromJobs(r));
        sb.append(section("Experience")).append(itemsJobs(r.getJobs()));
        sb.append(section("Education")).append(itemsEducation(r.getEducations()));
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
        return preamble(title + " – Experience") + itemsJobs(list) + endDoc();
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

    private String section(String name) { return "\\resumeSection{" + esc(name) + "}\n"; }

    private String itemsEducation(Set<Education> list) {
        if (list == null || list.isEmpty()) return text("No education entries.");
        StringBuilder sb = new StringBuilder();
        for (Education e : list) {
            String degree = esc(nullToEmpty(e.getDegree()));
            String fos = e.getFieldOfStudy() != null ? (" (\\textit{" + esc(e.getFieldOfStudy()) + "})") : "";
            String school = e.getSchoolName() != null ? esc(e.getSchoolName()) : "";
            String dates = dateRange(e.getStartDate(), e.getEndDate());
            sb.append("\\entry{" + degree + fos + " \\textemdash{} " + school + "}{" + esc(dates) + "}\n");
            if (e.getLocation() != null && !e.getLocation().isEmpty()) {
                sb.append("\\subentry{" + esc(e.getLocation()) + "}\n");
            }
            sb.append("\\smallsep\n");
        }
        return sb.toString();
    }

    private String itemsJobs(Set<Job> list) {
        if (list == null || list.isEmpty()) return text("No experience yet.");
        StringBuilder sb = new StringBuilder();
        for (Job j : list) {
            String role = esc(nullToEmpty(j.getJobTitle()));
            String company = j.getCompanyName() != null ? esc(j.getCompanyName()) : "";
            String loc = j.getLocation() != null ? esc(j.getLocation()) : "";
            String dates = dateRange(j.getStartDate(), j.getEndDate());
            sb.append("\\entry{" + role + " \\textemdash{} " + company + (loc.isEmpty()?"":" ("+loc+")") + "}{" + esc(dates) + "}\n");
            if (j.getResponsibilities() != null && !j.getResponsibilities().isEmpty()) {
                sb.append("\\begin{itemize}\n");
                j.getResponsibilities().forEach(r -> sb.append("  \\item ").append(esc(nullToEmpty(r.getDescription()))).append("\n"));
                sb.append("\\end{itemize}\n");
            } else if (j.getJobDescription() != null && !j.getJobDescription().isEmpty()) {
                sb.append(esc(j.getJobDescription())).append("\\\n");
            }
            sb.append("\\smallsep\n");
        }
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

    // Helpers to lift resume owner info and format summary/dates
    private String displayName(Resume r) {
        if (r.getUser() != null) {
            String fn = nullToEmpty(r.getUser().getFirstName());
            String ln = nullToEmpty(r.getUser().getLastName());
            String full = (fn + " " + ln).trim();
            if (!full.isEmpty()) return full;
            if (r.getUser().getUsername() != null) return r.getUser().getUsername();
        }
        return r.getTitle() != null ? r.getTitle() : "Resume";
    }

    private String ownerContact(Resume r) {
        if (r.getUser() == null) return "";
        StringBuilder line = new StringBuilder();
        if (r.getUser().getEmail() != null && !r.getUser().getEmail().isEmpty()) {
            line.append(esc(r.getUser().getEmail()));
        }
        if (r.getUser().getPhoneNumber() != null && !r.getUser().getPhoneNumber().isEmpty()) {
            if (!line.isEmpty()) line.append(" \\textbullet{} ");
            line.append(esc(r.getUser().getPhoneNumber()));
        }
        if (r.getUser().getLinkedInLink() != null && !r.getUser().getLinkedInLink().isEmpty()) {
            if (!line.isEmpty()) line.append(" \\textbullet{} ");
            line.append("\\href{" + esc(r.getUser().getLinkedInLink()) + "}{LinkedIn}");
        }
        if (r.getUser().getGithubLink() != null && !r.getUser().getGithubLink().isEmpty()) {
            if (!line.isEmpty()) line.append(" \\textbullet{} ");
            line.append("\\href{" + esc(r.getUser().getGithubLink()) + "}{GitHub}");
        }
        if (line.isEmpty()) return "";
        return "{\\centering " + line + "\\par}\n";
    }

    private String dateRange(java.time.LocalDate start, java.time.LocalDate end) {
        String s = start != null ? start.toString() : "";
        String e = end != null ? end.toString() : "Present";
        if (s.isEmpty()) return e;
        return s + " -- " + e;
    }

    private String summaryFromJobs(Resume r) {
        // Simple heuristic: use first job title/company as summary seed if present
        if (r.getJobs() != null && !r.getJobs().isEmpty()) {
            Job j = r.getJobs().iterator().next();
            String role = nullToEmpty(j.getJobTitle());
            String company = j.getCompanyName() != null ? (" at " + j.getCompanyName()) : "";
            String s = (role + company).trim();
            if (!s.isEmpty()) {
                return esc("Experienced " + s + ".") + "\n";
            }
        }
        return esc("Results-driven professional with experience across the sections below.") + "\n";
    }
}
