# RESUMEBUILDER

A Spring Boot demo project with user authentication, roles, and seed data.

---

## 🚀 Getting Started

### 1. Clone the Repository

You can either use IntelliJ IDEA or VS Code, or clone with Git CLI.

#### Option A – IntelliJ IDEA (New Project from Version Control)
1. Open IntelliJ IDEA
2. Go to **File → New → Project from Version Control**
3. Paste the repo URL:
   ```
   https://github.com/<your-org>/<your-repo>.git
   ```
4. Click **Clone**

#### Option B – VS Code (Git: Clone)
1. Open VS Code
2. Open the **Command Palette** (`Ctrl+Shift+P` or `Cmd+Shift+P` on Mac)
3. Search for **Git: Clone**
4. Paste the repo URL:
   ```
   https://github.com/<your-org>/<your-repo>.git
   ```
5. Choose a local folder
6. When prompted, click **Open** to open the project in VS Code

#### Option C – Git CLI
Run these commands in your terminal:
```bash
git clone https://github.com/<your-org>/<your-repo>.git
cd <your-repo>
```

---

### 2. Open the Project

- **Gradle Project**: Both IntelliJ and VS Code will detect it’s a Gradle project and download dependencies automatically.
- **JDK**: Make sure your SDK is set to **Java 21**.

In IntelliJ: **File → Project Structure → Project SDK**  
In VS Code: install **Extension Pack for Java** + **Spring Boot Extension Pack**.

---

### 3. Run the Application

#### IntelliJ – The green arrow
1. Open the main class:
   ```
   src/main/java/com/cs466/RESUMEBUILDER/ResumebuilderApplication.java
   ```
2. Click the green ▶️ arrow next to the `main` method
3. The app will start on [http://localhost:8080](http://localhost:8080)

#### VS Code – Run the main class
1. Open the same file (`ResumebuilderApplication.java`)
2. Above the `main` method, click the green ▶️ **Run | Debug** button
3. The app will start on [http://localhost:8080](http://localhost:8080)

---

### 4. Database

- By default, the app uses an **in-memory H2 database** (great for local development).
- Data resets each time you restart the app.

### DOCKER DATABASE
Run commands 
- First Time: docker-compose up -d
- Other times: docker-compose start and docker-compose stop
- ***docker start mysql_db and docker stop mysql_db

#### H2 Console
You can explore the database in the browser:

- URL: [http://localhost:8080/database](http://localhost:8080/database)
- JDBC URL: `jdbc:h2:mem:testdb`
- User: `FantasticFour`
- Password: *(leave blank)*

---

## ✅ Troubleshooting

- **Dependencies not resolving?**
    - IntelliJ: **File → Invalidate Caches / Restart** and reimport Gradle
    - VS Code: Run `./gradlew build` in the terminal to trigger dependency download

- **Green arrow won’t run?**  
  Use the Gradle wrapper instead:
  ```bash
  ./gradlew bootRun
  ```

- **Database connection issues?**  
  Check the startup logs. You should see:
  ```
  HikariPool-1 - Added connection conn0: url=jdbc:h2:mem:testdb user=SA
  ```
  If not, verify that you’re running with the correct datasource settings or profile.

---

## 📖 Helpful Gradle Commands

Clean and rebuild:
```bash
./gradlew clean build
```

---
