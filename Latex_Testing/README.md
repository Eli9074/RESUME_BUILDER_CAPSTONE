# Resume Generator with LaTeX and PDF Export

This Spring Boot application allows users to create professional resumes through a web interface. The application generates a LaTeX-formatted PDF document from the user's input.

## Prerequisites

1. Java 17 or higher
2. Maven
3. LaTeX installation (TeX Live or MiKTeX)
   - For Windows: Install MiKTeX from https://miktex.org/download
   - For Linux: `sudo apt-get install texlive-full`
   - For macOS: Install MacTeX from https://www.tug.org/mactex/

## Running the Application

1. Clone the repository
2. Navigate to the project directory
3. Run the application:
   ```bash
   mvn spring-boot:run
   ```
4. Open your browser and visit: http://localhost:8080

## Usage

1. Fill out the resume form with your information
2. Click "Generate PDF Resume"
3. Your resume will be generated and downloaded as a PDF file

## Features

- Web-based resume form
- LaTeX formatting for professional output
- PDF generation
- Clean and responsive design
- Professional resume sections:
  - Personal Information
  - Professional Summary
  - Education
  - Experience
  - Skills
  - Certifications

## Technical Details

- Built with Spring Boot
- Uses Thymeleaf for templating
- LaTeX for PDF generation
- Responsive HTML/CSS form