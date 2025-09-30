Detailed System Design - Resume Builder

DETAILED PAGE COMPONENTS

DATBASE SCHEMA
## Tables

---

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


FUNCTIONS
