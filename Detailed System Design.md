# Detailed System Design - Resume Builder

## DETAILED PAGE COMPONENTS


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
| Major        |             |
| Minor        |             |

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
- function registerUser(email: string, password: string, profile: any)
- function login(email: string, password: string)
- function assignRole(userId: number, roleId: number)
- function authorize(userId: number, action: string)

### Educations
- function createEducation(userId: number, data: any)
- function updateEducation(educationId: number, data: any)
- function deleteEducation(educationId: number)
- function getEducation(educationId: number)
- function listEducations(userId: number, filters?: any)

### Jobs
- function createJob(userId: number, data: any)
- function updateJob(jobId: number, data: any)
- function deleteJob(jobId: number)
- function listJobs(userId: number, filters?: any)

### Job Responsibilities
- function addJobResponsibility(jobId: number, text: string)
- function updateJobResponsibility(id: number, text: string)
- function deleteJobResponsibility(id: number)
- function reorderJobResponsibilities(jobId: number, ids: number[])

### Skills
- function createSkill(userId: number, data: any)
- function updateSkill(id: number, data: any)
- function deleteSkill(id: number)
- function listSkills(userId: number, filters?: any)

### Certifications
- function createCertification(userId: number, data: any)
- function updateCertification(id: number, data: any)
- function deleteCertification(id: number)
- function listCertifications(userId: number, filters?: any)

### Projects
- function createProject(userId: number, data: any)
- function updateProject(id: number, data: any) 
- function deleteProject(id: number) 
- function listProjects(userId: number, filters?: any) 

### Resumes
- function createResume(userId: number, templateId: number, title: string) 
- function updateResume(resumeId: number)
- function deleteResume(resumeId: number) 
- function getResume(resumeId: number) 
- function listResumes(userId: number) 

### Templates
- function createTemplate(name: string, tex_body: string, is_public: boolean) 
- function updateTemplate(templateId: number, tex_body: string)
- function listTemplates(filter?: any) 
- function getTemplate(templateId: number) 

### LaTeX pipeline
- function saveResume(resumeId: number) 
- function mapToTemplate(resolvedResume: any, template: any): string;
- function compileLatex(jobId: string)
- function getPdf(resumeId: number)
