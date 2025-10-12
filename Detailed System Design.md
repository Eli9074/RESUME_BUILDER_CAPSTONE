# Detailed System Design - Resume Builder
## SYSTEM ARCHITECTURE OVERVIEW 
- Web App Architecuture(Can work to implement more mobile functionality if extra time)
## PAGE FLOW
```mermaid
flowchart TD
%% ===== Nodes =====
A[Register Page → Create Account] --> B[Login Page → Sign In]
B --> C[Home Page / Dashboard]

%% Home Navigation
C --> D[Create New Resume → Enter Info]
C --> E[View My Resumes → See Previous Resumes]
C --> F[Edit Profile → Update User Info]

%% Create Resume Flow
D --> L[View / Select Template]
L --> G[Save Resume]
G --> H[Print / Export to PDF]

%% Edit Resume Flow
E --> I[View or Edit Resume]
I --> L2[View / Select Template]
L2 --> J[Save Changes / Export PDF]
J --> E

%% Edit Profile Flow
F --> K[Save Profile Changes]

%% Styling
classDef page fill:#f8f9fa,stroke:#333,stroke-width:1px,color:#000,font-size:14px,font-weight:bold;
class A,B,C,D,E,F,G,H,I,J,K,L,L2 page;
```

## DETAILED PAGE COMPONENTS
## **Fronted Page Structure** :

# **Home.html**

| Component                | Description                                                                       |
| ------------------------ | --------------------------------------------------------------------------------- |
| **Navigation Bar**       | Displays logo, links to Resume List, New Resume, Profile, and Logout.             |
| **Hero Section**         | Personalized welcome message (`Hello, Dr.Ma`) and summary of resumes created. |
| **Quick Actions Panel**  | Buttons for “Create New Resume,” “View My Resumes,” and “Edit Profile.”           |
| **Resume Statistics**    | Displays total resumes, recent updates, and completion rate via cards or charts.  |
| **Recent Activity Feed** | Lists recent resume edits, downloads, or additions.                               |


## **Fronted function**
- function loadDashboardData(userId);
- function renderActivityFeed(activities);
- function renderResumeStats(stats);
- function navigateTo(page);

## **Login.html**
## ** Main Components **
-- Login Form (email, password)

-- Remember Me checkbox

-- Error message container

-- Link to Register

## **Fronted function**
function handleLogin(event);
function validateLoginInput(email, password);
function displayLoginError(message);

# **Register.html**

## **Components:**

-- Registration Form (First Name, -- Last Name, Email, Password, Confirm Password)

-- Profile Details (Pronouns, LinkedIn, GitHub, Phone)

--  Submit Button

## **Fronted function**

- function handleRegister(event);
- function validateRegisterForm(data);
- function showSuccessMessage();
- function redirectToLogin();

 ## **UX Features:**

-- Real-time input validation

-- Password match confirmation

-- Progress bar for completion

# **New_Resume.html**

## **Layout Structure:**
------------------------------------------------
| Navigation Bar | Profile | Save/Export Button |
------------------------------------------------
| Left Sidebar   | Resume Sections (Form)      |
| Right Section  | Live Resume Preview         |
------------------------------------------------

## **Sections / Components:**

| Section                     | Fields                                      |
| --------------------------- | ------------------------------------------- |
| **Personal Info**           | Name, Pronouns, Contact, LinkedIn, GitHub   |
| **Education**               | Institution, Degree, Major, Start/End Dates |
| **Experience**              | Job Title, Company, Description, Dates      |
| **Skills**                  | Hard Skills, Soft Skills, Tech Stack        |
| **Awards & Certifications** | Titles, Dates, Descriptions                 |
| **Projects**                | Project Name, Description, Link             |

## **Fronted function**

- function addSection(type);
- function removeSection(sectionId);
- function updateField(sectionId, field, value);
- function saveResumeDraft();
- function previewResumeLive();
- function submitResumeToBackend();


# **Resume_List.html**
## **Purpose:**

Allows users to manage all their resumes — edit, view, download, or delete.

## **Main Components:**

-- Search Bar / Filter Controls

-- Resume Cards/Grid View

-- Action Buttons (Edit, Delete, Download PDF)

## **Frontend Functions:**
- function fetchUserResumes();
- function renderResumeList(resumes);
- function handleEditResume(resumeId);
- function handleDeleteResume(resumeId);
- function downloadResumePDF(resumeId);



# **Admin.html (Admin Dashboard)**
## **Purpose:**

-- Accessible only by admin users to manage templates, user roles, and analytics.

## **Components:**
| Component                 | Description                                         |
| ------------------------- | --------------------------------------------------- |
| **User Management Table** | Lists users with roles and activity                 |
| **Template Management**   | Upload, edit, and publish LaTeX templates           |
| **Analytics Section**     | Displays user statistics and system activity charts |


## **Frontend Functions:**
- function fetchAllUsers();
- function updateUserRole(userId, roleId);
- function listTemplates();
- function updateTemplate(templateId);
- function renderSystemStats();

# **viewTemplate.html**
## **Purpose:**

-- Intermediate page for selecting a template based on generic previews.

## **Components:**
| Component                 | Description                                         |
| ------------------------- | --------------------------------------------------- |
| **Template List**         | Shows previews of generic templates.                |

## **Frontend Functions:**
- function fetchTemplates();
- function renderPreview();
- function selectTemplate();

## **Styling and Design System **

## **Color Palette**
## **Quantum Dark Theme Foundation:**

-- Primary Background: Deep space blue

-- Secondary Background: Dark cosmic

-- Surface Elements: Starlight gray

## **Text Hierarchy:**

-- Primary Text: #e0e0e0 (Pure white)

-- Secondary Text: #a0a0a0 (Starlight gray)

-- Muted Text: #6c757d (Cosmic dust)

## **Typography**
## **Font Families:**

-- Headings: Orbitron (Futuristic, tech-inspired)

-- Body Text: Exo 2 (Clean, readable sans-serif)

-- Code/Mono: Fira Code (Technical elements)

-- Font Scale:

-- H1: 2.5rem (40px) - Page titles

-- H2: 2rem (32px) - Section headers

-- H3: 1.5rem (24px) - Subsection headers

-- Body: 1rem (16px) - Main content

-- Small: 0.875rem (14px) - Labels, captions



## Database Languague: MySQL using an h2 database for development 

## Database Schema: Tables

### **Users**
| Column             | Description |
|--------------------|-------------|
| UserID             | Primary Key |
| First Name         |             |
| Last Name          |             |
| Email              |             |
| Phone Number       |             |
| LinkedIn Link      |             |
| Github Profile Link|             |
| Pronouns           |             |

---

### **Roles**
| Column | Description |
|--------|-------------|
| RoleID | Primary Key |
| Name   | e.g., Admin, User |

---

### **Resumes**
| Column             | Description |
|--------------------|-------------|
| ResumeID           | Primary Key |
| UserID             | FK → Users  |
| CreationDate       |             |
| Education          | List of EducationIDs |
| Jobs               | List of JobIDs |
| Awards             | List of AwardIDs |
| Soft Skills        | List of Soft_Skill_IDs |
| Hard Skills        | List of Hard_Skill_IDs |
| Tech Proficiencies | List of Tech_Proficiency_IDs |
| Certifications     | List of Certification_IDs |
| Projects           | List of Project_IDs |

---

### **Educations**
| Column       | Description |
|--------------|-------------|
| EducationID  | Primary Key |
| Name         | School / Institution |
| Start Date   |             |
| End Date     |             |
| Form of Education | e.g., University, Bootcamp |
| Degree       | e.g., BS, MS |
| FieldOfStudy |              |

---

### **Jobs**
| Column        | Description |
|---------------|-------------|
| JobID         | Primary Key |
| Company       |             |
| Job Title     |             |
| Start Date    |             |
| End Date      |             |
| Job Description |           |
| is_remote     | Boolean     |
| Industry      |             |
| Location      |             |

---

### **Job_Responsibilities**
| Column                   | Description |
|---------------------------|-------------|
| Job_ResponsibilityID      | Primary Key |
| JobID                     | FK → Jobs   |
| Responsibility_description|             |

---

### **Awards**
| Column         | Description |
|----------------|-------------|
| AwardID        | Primary Key |
| AwardType      |             |
| Award_Description |          |
| Date Received  |             |

---

### **Soft_Skills**
| Column           | Description |
|------------------|-------------|
| Soft_Skill_ID    | Primary Key |
| Soft_Skill_Description |       |

---

### **Hard_Skills**
| Column           | Description |
|------------------|-------------|
| Hard_Skill_ID    | Primary Key |
| Hard_Skill_Description |       |

---

### **Tech_Proficiencies**
| Column              | Description |
|---------------------|-------------|
| Tech_Proficiency_ID | Primary Key |
| Name / Language     | e.g., Java, Python, React |

---

### **Certifications**
| Column              | Description |
|---------------------|-------------|
| Certification_ID    | Primary Key |
| Certification_Description |       |
| Date Received       |             |
| Expiration Date     | Optional    |

---

### **Projects**
| Column              | Description |
|---------------------|-------------|
| Project_ID          | Primary Key |
| Project Name        |             |
| Project_Description |             |
| Personal Contribution |           |
| Project Link        |             |


## Functions
### Auth & Users
- function registerUser(email: string, password: string, profile: ProfileDTO): UserDTO
- function login(email: string, password: string): { success: true }
- function assignRole(userId: number, roleId: number): { success: true }
- function authorize(userId: number, action: string): { allowed: boolean }

### Educations
- function createEducation(resumeId: number, data: EducationCreateDTO): EducationDTO
- function updateEducation(educationId: number, data: Partial<EducationCreateDTO>): EducationDTO
- function deleteEducation(educationId: number): { success: true }
- function getEducation(educationId: number): EducationDTO
- function listEducations(resumeId: number, filters?: { included?: boolean }): EducationDTO[]

### Jobs
- function createJob(resumeId: number, data: JobCreateDTO): JobDTO
- function updateJob(jobId: number, data: Partial<JobCreateDTO>): JobDTO
- function deleteJob(jobId: number): { success: true }
- function listJobs(resumeId: number, filters?: { included?: boolean }): JobDTO[]

### Job Responsibilities
- function addJobResponsibility(jobId: number, text: string): JobRespDTO
- function updateJobResponsibility(id: number, text: string): JobRespDTO
- function deleteJobResponsibility(id: number): { success: true }
- function reorderJobResponsibilities(jobId: number, ids: number[]): JobRespDTO[]

### Skills
- function createSkill(resumeId: number, data: SkillCreateDTO): SkillDTO
- function updateSkill(id: number, data: Partial<SkillCreateDTO>): SkillDTO
- function deleteSkill(id: number): { success: true }
- function listSkills(resumeId: number, filters?: { type?: "HARD"|"SOFT"|"TECH"; included?: boolean }): SkillDTO[]

### Certifications
- function createCertification(resumeId: number, data: CertificationCreateDTO): CertificationDTO
- function updateCertification(id: number, data: Partial<CertificationCreateDTO>): CertificationDTO
- function deleteCertification(id: number): { success: true }
- function listCertifications(resumeId: number, filters?: { included?: boolean }): CertificationDTO[]

### Projects
- function createProject(resumeId: number, data: ProjectCreateDTO): ProjectDTO
- function updateProject(id: number, data: Partial<ProjectCreateDTO>): ProjectDTO
- function deleteProject(id: number): { success: true }
- function listProjects(resumeId: number, filters?: { included?: boolean }): ProjectDTO[]

### Resumes
- function createResume(userId: number, templateId: number, title: string): ResumeDTO
- function updateResume(resumeId: number, data: Partial<ResumeDTO>): ResumeDTO
- function deleteResume(resumeId: number): { success: true }
- function getResume(resumeId: number): ResumeDTO
- function listResumes(userId: number): ResumeDTO[]
  
### Templates
- function createTemplate(name: string, tex_body: string, is_public: boolean): TemplateDTO
- function updateTemplate(templateId: number, tex_body: string): TemplateDTO
- function listTemplates(filter?: { isPublic?: boolean }): TemplateDTO[]
- function getTemplate(templateId: number): TemplateDTO

### LaTeX pipeline
- function saveResume(resumeId: number): ResolvedResume
- function mapToTemplate(resolvedResume: ResolvedResume, template: TemplateDTO): string
- function compileLatex(jobId: string): { success: boolean; log?: string }
- function getPdf(resumeId: number): CompiledPdfDTO
