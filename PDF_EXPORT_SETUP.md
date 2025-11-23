# PDF Export Tools Setup Guide

This document provides instructions for installing the necessary tools to enable PDF export functionality in the Resume Builder application.

## Prerequisites

The Resume Builder application uses LaTeX to generate professional PDF resumes. To use the PDF export feature, you need to install a LaTeX distribution on your system.

## Installation Instructions

### Windows

1. **Download MiKTeX** (recommended for Windows)
   - Visit: https://miktex.org/download
   - Download the installer for Windows
   - Run the installer and follow the setup wizard

2. **Installation Options**
   - Choose "Install MiKTeX for all users" or "Install MiKTeX for current user only"
   - Select "Install missing packages on-the-fly: Yes" to automatically download required packages

3. **Verify Installation**
   - Open Command Prompt or PowerShell
   - Run: `pdflatex --version`
   - You should see version information if installed correctly

### macOS

1. **Download MacTeX**
   - Visit: https://www.tug.org/mactex/
   - Download MacTeX.pkg (approximately 4GB)
   - Open the downloaded .pkg file and follow the installer

2. **Alternative: BasicTeX (Smaller)**
   - Visit: https://www.tug.org/mactex/morepackages.html
   - Download BasicTeX.pkg (much smaller, ~100MB)
   - You may need to install additional packages manually

3. **Verify Installation**
   - Open Terminal
   - Run: `pdflatex --version`
   - You should see version information if installed correctly

## Required LaTeX Packages

The Resume Builder application uses the following LaTeX packages (most are included in standard distributions):

- `geometry` - Page layout and margins
- `fontenc` and `lmodern` - Font encoding and modern fonts
- `parskip` - Paragraph spacing
- `titlesec` - Section title formatting
- `enumitem` - List customization
- `xcolor` - Color support
- `hyperref` - Hyperlinks and PDF metadata

Most LaTeX distributions include these packages by default. If you encounter missing package errors, MiKTeX will automatically download them on first use.

## Testing the Installation

1. **Start the Resume Builder application**
   ```bash
   cd RESUMEBUILDER
   ./gradlew bootRun
   ```

2. **Access the application**
   - Navigate to `http://localhost:8080`
   - Log in with your credentials
   - Create or select a resume

3. **Test PDF Export**
   - Go to the Resume List page
   - Click on any "PDF" or section export link
   - The system will generate and download a PDF file
   - If successful, you should see a professionally formatted resume

## Troubleshooting

### "pdflatex not found" Error
- **Solution**: Ensure the LaTeX distribution is installed and added to your system PATH
- **Windows**: Restart your terminal or IDE after installation
- **macOS/Linux**: You may need to reload your shell configuration

### Missing Package Errors
- **MiKTeX**: Enable automatic package installation in MiKTeX Console
- **TeX Live**: Install the full distribution or use `tlmgr install <package-name>`

### PDF Generation Fails
1. Check application logs in `RESUMEBUILDER/app.log`
2. Look for LaTeX compilation errors
3. Verify pdflatex is accessible from the command line: `pdflatex --version`
4. Ensure sufficient disk space for temporary files

### Permission Issues (Linux/macOS)
- LaTeX may need write permissions to create temporary files
- Ensure the application has write access to its working directory

## Additional Resources

- **MiKTeX Documentation**: https://docs.miktex.org/
- **TeX Live Documentation**: https://www.tug.org/texlive/doc.html
- **LaTeX Project**: https://www.latex-project.org/get/

## Export Features

The Resume Builder provides the following PDF export options:

- **Full Resume**: Complete resume with all sections
- **Education**: Education history only
- **Jobs**: Work experience and responsibilities
- **Skills**: Hard and soft skills
- **Projects**: Project portfolio
- **Certifications**: Professional certifications
- **Awards**: Awards and achievements
- **Tech**: Technical proficiencies

All exports maintain professional formatting with proper typography, spacing, and layout.

## Support

If you encounter issues with PDF export after following this guide:
1. Check that pdflatex is in your system PATH
2. Review the application logs for detailed error messages
3. Verify all required LaTeX packages are installed
4. Try a simple pdflatex test command to ensure LaTeX is working correctly
