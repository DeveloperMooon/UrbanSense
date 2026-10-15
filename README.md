# UrbanSense — Smart City Complaint Management System

UrbanSense is a Java web application prototype for recording and tracking common urban complaints such as damaged roads, garbage collection, and streetlight issues.

## Features
- Register a complaint with title, description, location, and category.
- View complaints in a dashboard.
- Update complaint status (Pending, In Progress, Resolved).
- Store complaint records in MySQL.
- Responsive interface using HTML, CSS, and Bootstrap.

## Technology stack
- Java 17
- Jakarta Servlet 6
- Apache Tomcat 10.1+
- JDBC and MySQL
- Maven
- HTML, CSS, Bootstrap

## Requirements
- JDK 17
- MySQL Server and MySQL Workbench (optional, for running SQL)
- Apache Maven (or Eclipse's Maven integration)
- Apache Tomcat 10.1

## 1. Create the database
Open MySQL Workbench and execute `database/schema.sql`.

## 2. Configure database credentials
Set environment variables before starting Eclipse/Tomcat, or edit the local environment configuration in `DBConnection.java` (do not commit real passwords).

Windows PowerShell example:
```powershell
$env:URBANSENSE_DB_URL="jdbc:mysql://localhost:3306/urbansense?useSSL=false&serverTimezone=UTC"
$env:URBANSENSE_DB_USER="root"
$env:URBANSENSE_DB_PASSWORD="YOUR_LOCAL_MYSQL_PASSWORD"
```
Then launch Eclipse from that same PowerShell session if you want Eclipse/Tomcat to inherit those variables. Alternatively, use your IDE's Run Configuration environment-variable settings.

The application deliberately does not include a real database password.

## 3. Import into Eclipse
1. Extract the ZIP.
2. Eclipse → File → Import → Maven → Existing Maven Projects.
3. Select the extracted `UrbanSense_GitHub_Package` folder containing `pom.xml`.
4. Finish and wait for Maven dependencies to download.
5. Set project JRE to Java 17 if needed.
6. Add an Apache Tomcat 10.1 runtime and add the UrbanSense project to it.

## 4. Build
From the project folder:
```bash
mvn clean package
```
The deployable WAR should be created at `target/UrbanSense.war`.

If Maven is not installed separately, use Eclipse: right-click project → Run As → Maven build… → Goals: `clean package`.

## 5. Run
Deploy `target/UrbanSense.war` to Tomcat 10.1. Start Tomcat, then open:
`http://localhost:8080/UrbanSense/`

If using Eclipse, the context path can vary; check Project Properties → Web Project Settings or the deployed module shown in the Servers tab.

## Troubleshooting
- **Could not find or load main class org.apache.catalina.startup.Bootstrap**: Eclipse may be pointing at an incomplete or incorrect Tomcat installation. Verify the selected Tomcat folder contains `bin`, `conf`, `lib`, and `webapps`, and that `bin/bootstrap.jar` and `lib/catalina.jar` exist. Re-extract a complete Tomcat 10.1 ZIP from the official Apache Tomcat site if needed, then create a new Runtime Environment pointing to that extracted folder.
- **Access denied for user**: verify the local MySQL username/password and that MySQL service is running.
- **Communications link failure**: check MySQL is running and port 3306 is correct.
- **404**: verify the deployed context path and that the WAR was deployed.
- **500**: check the Tomcat console/logs for the underlying exception.

## GitHub upload
Create a new public repository named `UrbanSense` (or another suitable name). Do not commit database passwords. From this folder:
```bash
git init
git add .
git commit -m "Add UrbanSense smart city complaint management system"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/YOUR-REPOSITORY.git
git push -u origin main
```
Replace the URL with your actual repository URL.

## Project scope
This is a foundational complaint-management prototype. Authentication, role-based access, department assignment, notifications, maps, AI, and IoT are future enhancements unless implemented separately.
