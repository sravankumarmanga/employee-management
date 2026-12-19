# Employee Management

A small Spring Boot starter project for learning local development, Git/GitHub, Jenkins, Docker and Kubernetes.

## Requirements

- JDK 21
- VS Code with Extension Pack for Java and Spring Boot Extension Pack
- Internet access for Maven to download dependencies

## Open in VS Code

1. Extract the ZIP file.
2. In VS Code, choose **File → Open Folder**.
3. Select the extracted `employee-management` folder (the folder containing `pom.xml`).
4. Allow Java and Maven extensions to import the project.

## Run the application

Open the VS Code terminal in the project folder and run:

Windows:
```powershell
mvn spring-boot:run
```

If Maven is not installed, install Maven or use the Spring Boot Dashboard after the project has been imported. A Maven Wrapper can be added in a later setup step.

## Test in your browser or Postman

- http://localhost:8080/
- http://localhost:8080/api/hello
- http://localhost:8080/api/status

Expected `/api/status` response:
```json
{
  "status": "UP",
  "application": "employee-management"
}
```

## Run tests

```powershell
mvn test
```

## Project structure

```text
employee-management/
├── pom.xml
├── README.md
├── .gitignore
└── src/
    ├── main/
    │   ├── java/com/example/employeemanagement/
    │   │   ├── EmployeeManagementApplication.java
    │   │   └── controller/HelloController.java
    │   └── resources/application.properties
    └── test/
        └── java/com/example/employeemanagement/
            └── EmployeeManagementApplicationTests.java
```

This starter intentionally has no database dependency yet. We will add MySQL and employee CRUD functionality after confirming that the basic Spring Boot application runs locally.
