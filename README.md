# UrbanSense — Smart City Complaint Management System

UrbanSense is a Java web-based Smart City Complaint Management System that allows citizens to report common civic issues and track their status.

The application provides a dashboard to register complaints, view submitted records, and update complaint statuses using a MySQL database.

## Features

- Register complaints with a title, category, location, and description.
- View submitted complaints in a dashboard.
- Update complaint status:
  - Pending
  - In Progress
  - Resolved
- Store complaint records in MySQL.
- Display the total number of complaints.
- Responsive user interface using HTML, CSS, and Bootstrap.

## Technology Stack

- Java (JDK 17+)
- Jakarta Servlet API 6.0
- Apache Tomcat 10.1
- JDBC
- MySQL
- MySQL Connector/J 9.3.0
- Apache Maven 3.10.0
- HTML, CSS, Bootstrap

## Project Structure

```text
UrbanSense/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/urbansense/
│       │       ├── config/
│       │       │   └── DBConnection.java
│       │       ├── dao/
│       │       │   └── ComplaintDAO.java
│       │       ├── model/
│       │       │   └── Complaint.java
│       │       └── web/
│       │           └── UrbanSenseServlet.java
│       └── webapp/
├── database/
│   └── schema.sql
├── pom.xml
└── README.md
```

## Requirements

- JDK 17 or newer
- MySQL Server
- MySQL Workbench (optional)
- Apache Maven 3.10.0
- Apache Tomcat 10.1
- Visual Studio Code or another Java IDE


## Database Setup

1. Start MySQL Server.
2. Open MySQL Workbench and connect to your local MySQL instance.
3. Open the project's `database/schema.sql` file.
4. Execute the complete SQL script using the lightning bolt button.
5. Confirm that the `urbansense` database and `complaints` table have been created.

The `database/schema.sql` file contains the database creation script, table structure, and an optional sample complaint record.

**Note:** The application uses the `citizen_name` database column to store the complaint title.

## Database Configuration


The application reads database credentials from environment variables.

Open PowerShell and configure:

```powershell
$env:URBANSENSE_DB_URL="jdbc:mysql://localhost:3306/urbansense?useSSL=false&serverTimezone=UTC"
$env:URBANSENSE_DB_USER="root"
$env:URBANSENSE_DB_PASSWORD="LOCAL_MYSQL_PASSWORD"
```

Replace the password placeholder with your local MySQL password.

Do not upload real database credentials to GitHub.

## Setup in Visual Studio Code

1. Extract or clone the UrbanSense repository.
2. Open the UrbanSense project folder in VS Code.
3. Make sure the folder contains `pom.xml`.
4. Open the integrated terminal.
5. Configure the MySQL environment variables in that terminal.
6. Ensure that MySQL Server is running.
7. Run `mvn clean verify`.

## Build the Project

From the folder containing `pom.xml`, execute:

```powershell
mvn clean verify
```

The generated WAR file will be available at:

```text
target/UrbanSense.war
```

`verify` compiles the application and runs the unit tests. Maven downloads dependencies to the local Maven cache; no database password is stored in the project.

## Run Using Apache Tomcat

Configure the Tomcat environment in PowerShell:

```powershell
$env:JAVA_HOME = "C:\Program Files\Java\jdk-26.0.2.1"
$env:Path = "$env:JAVA_HOME\bin;$env:Path"

$env:CATALINA_HOME = "$env:USERPROFILE\Desktop\urbansense\apache-tomcat-10.1.61-windows-x64\apache-tomcat-10.1.61"

$env:CATALINA_BASE = $env:CATALINA_HOME
```

Copy the WAR file into Tomcat:

```powershell
Copy-Item ".\target\UrbanSense.war" "$env:CATALINA_HOME\webapps\UrbanSense.war" -Force
```

Start Tomcat:

```powershell
& "$env:CATALINA_HOME\bin\startup.bat"
```

Open the application in your browser:

```text
http://localhost:8080/UrbanSense/
```

## Testing

The following operations have been tested locally:

| Test | Result |
|---|---|
| Complaint validation unit tests | Run with `mvn test` |
| MySQL database connection | Verify locally after configuring MySQL |
| Complaint registration | Verify locally after deployment |
| Complaint listing | Verify locally after deployment |
| Complaint status update | Verify locally after deployment |

Deletion functionality has not been verified.

## Troubleshooting

**HTTP 500**
- Check the Tomcat logs.
- Verify database credentials and database table structure.
- Check JDBC driver availability.

**Access denied for user**
- Verify the MySQL username and password.

**Communications link failure**
- Ensure MySQL Server is running.
- Verify the database port is 3306.

**404 Not Found**
- Check whether the WAR file has been deployed.
- Verify the application context path.

**Maven build failure**
- Make sure the terminal is opened in the folder containing `pom.xml`.

## GitHub Repository

Source code is maintained in the public GitHub repository:

https://github.com/DeveloperMooon/UrbanSense

The repository contains the project source code and setup documentation.

## Future Enhancements

- Citizen and administrator authentication.
- Role-based access control.
- Department-wise complaint assignment.
- Complaint notifications.
- Map-based complaint tracking.
- Analytics and reporting.

## Project Scope

UrbanSense is a foundational smart city complaint-management prototype developed using Java web technologies, Servlets, JDBC, and MySQL.
