# Project Server Walkthrough Commands

This guide contains all the key commands you need to start, build, run, and stop your Spring Boot application across different operating systems.

## Prerequisites
This project uses **Neo4j Graph Database**. You must have your local Docker container running before you start the Spring Boot server.

To start the database, open Docker Desktop, go to the "Containers" tab, and click the play button next to `museum-neo4j`.
Alternatively, run this in your terminal:
```powershell
docker start museum-neo4j
```

## 1. Windows Commands

**To Start the Live Server:**
Open your terminal (PowerShell or Command Prompt) in the project root folder (`d:\javaProjectSem2`) and run:
```powershell
.\mvnw.cmd spring-boot:run
```

**To Stop the Live Server:**
Press the following keys in the terminal where the server is running:
```text
Ctrl + C
```
*(If prompted with `Terminate batch job (Y/N)?`, type `Y` and press Enter).*

**To Build the Project (Create an executable JAR):**
```powershell
.\mvnw.cmd clean package
```

---

<!-- ## 2. macOS / Linux Commands

**Note:** Before running the wrapper for the first time, make sure it has execution permissions:
```bash
chmod +x mvnw
```

**To Start the Live Server:**
Open your terminal in the project root folder and run:
```bash
./mvnw spring-boot:run
```

**To Stop the Live Server:**
Press the following keys in the terminal where the server is running:
```text
Ctrl + C
```

**To Build the Project:**
```bash
./mvnw clean package
```

--- -->

## 3. Running the Compiled Project (All Platforms)

Once you have built the project using the `package` command above, Maven will generate a compiled `.jar` file in the `target` directory. You can run this file directly without Maven.

Run the following command in your terminal (using the current version from your `pom.xml`):
```bash
java -jar target/museum-app-0.0.1-SNAPSHOT.jar
```

*To stop this JAR server, use **Ctrl + C** just like before.*

## Closing the Project Completely
1. **Stop the server:** Use `Ctrl + C` in the terminal where `spring-boot:run` is executing.
2. **Stop the database:** Open Docker Desktop and click the stop icon next to `museum-neo4j`, or run `docker stop museum-neo4j` in a terminal.
3. **Close the IDE:** Safely exit your code editor.
