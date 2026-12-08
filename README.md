# Student Management System – Spring Boot REST API

A backend REST API developed using Spring Boot to manage student records with MySQL database integration, Spring Data JPA, input validation, email-based OTP verification, and centralized exception handling.

This project was developed as part of my learning journey in Java Full Stack Development to understand how different Spring Boot layers work together to build RESTful applications.

## Features

- **Student Registration:** Register individual students using REST APIs.
- **Bulk Student Registration:** Save multiple student records in a single request.
- **Retrieve All Students:** Fetch all registered student records.
- **Retrieve Student by ID:** Find a student using their unique ID.
- **Search by Name:** Retrieve a student using their name.
- **Search by Age:** Retrieve students whose age is greater than the specified age.
- **Input Validation:** Validate student details using Jakarta Bean Validation.
- **Email OTP Generation:** Generate a six-digit OTP during individual student registration.
- **Email Integration:** Send OTP through email using Spring Boot JavaMailSender.
- **OTP Verification:** Verify the generated OTP and clear it after successful verification.
- **Global Exception Handling:** Handle custom student-related exceptions using `@RestControllerAdvice`.
- **Standardized Response Structure:** Use a generic response class to maintain a consistent response format.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java 21 | Programming language |
| Spring Boot 4.2.0 | Backend framework |
| Spring Web MVC | REST API development |
| Spring Data JPA | Database operations |
| Hibernate | ORM implementation |
| MySQL | Relational database |
| Jakarta Validation | Request validation |
| JavaMailSender | Email integration |
| Maven | Dependency management |
| Lombok | Reduce boilerplate code |
| Eclipse IDE | Development environment |
| Postman | API testing |

## Project Architecture

The project follows a layered architecture to separate responsibilities and make the application easier to understand and maintain.

```text
SpringBoot_Student
│
├── src/main/java
│   └── com.jsp.SpringBoot_Student
│       │
│       ├── controller
│       │   └── StudentController.java
│       │
│       ├── entity
│       │   └── Student.java
│       │
│       ├── repository
│       │   └── StudentRepository.java
│       │
│       ├── service
│       │   ├── StudentService.java
│       │   └── EmailService.java
│       │
│       ├── exception
│       │   ├── GlobalExceptionHandler.java
│       │   └── StudentNotFound.java
│       │
│       ├── util
│       │   ├── OtpUtil.java
│       │   └── ResponseStructure.java
│       │
│       └── SpringBootStudentApplication.java
│
├── src/main/resources
│   ├── application.properties
│   └── application-local.properties
│
├── src/test/java
│
├── pom.xml
└── README.md
```

### Package Responsibilities

**1. Controller Layer – `controller`**

- Handles incoming HTTP requests.
- Maps API endpoints using Spring MVC annotations.
- Receives request data using `@RequestBody`, `@PathVariable`, and `@RequestParam`.
- Communicates with the service layer.
- Returns appropriate responses to API clients.

**2. Entity Layer – `entity`**

- Contains the `Student` entity.
- Maps Java objects to database tables using JPA annotations.
- Defines student attributes and validation constraints.
- Uses Lombok `@Data` to generate getters, setters, and other boilerplate methods.

**3. Repository Layer – `repository`**

- Extends `JpaRepository<Student, Integer>`.
- Provides built-in database operations.
- Uses Spring Data JPA derived query methods:
  - `findByname()`
  - `findByageGreaterThan()`

**4. Service Layer – `service`**

Contains the business logic of the application.

- `StudentService.java`: Handles student registration, retrieval, OTP generation, and verification.
- `EmailService.java`: Handles email sending using `JavaMailSender`.

**5. Exception Layer – `exception`**

- `StudentNotFound.java`: Defines a custom runtime exception.
- `GlobalExceptionHandler.java`: Uses `@RestControllerAdvice` and `@ExceptionHandler` to handle the custom exception centrally.

**6. Utility Layer – `util`**

- `OtpUtil.java`: Generates a random six-digit OTP.
- `ResponseStructure.java`: Defines a generic response structure containing status, data, and message.

## Student Entity

The `Student` entity contains the following fields:

| Field | Data Type | Description |
|---|---|---|
| id | int | Unique student ID |
| name | String | Student name |
| age | int | Student age |
| school | String | School name |
| email | String | Student email address |
| password | String | Student password |
| mobile | String | Mobile number |
| otp | String | Generated verification OTP |

### Validation Rules

The application uses Jakarta Bean Validation annotations.

| Field | Validation |
|---|---|
| name | Cannot be blank; minimum 3 and maximum 20 characters |
| age | Minimum age is 18 |
| school | Cannot be blank |
| email | Must follow a valid email format |
| password | Minimum 8 and maximum 20 characters, with uppercase, lowercase, number, and special character |
| mobile | Must contain a valid 10-digit Indian mobile number |

Validation is triggered using `@Valid` in the controller.

## REST API Endpoints

The following endpoints are currently implemented in `StudentController.java`.

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/save` | Register a student and initiate OTP email verification |
| POST | `/saveall` | Register multiple students |
| GET | `/findAll` | Retrieve all students |
| GET | `/find/{id}` | Retrieve a student by ID |
| GET | `/findname/{name}` | Find a student by name |
| GET | `/findage/{age}` | Find students older than the specified age |
| GET | `/verify/{id}/{otp}` | Verify the student's OTP |
| GET | `/email?toEmail={email}&otp={otp}` | Send an email containing the supplied OTP |

### API Request Examples

**1. Register a Student**

Endpoint:

`POST /save`

Request Body:

```json
{
    "name": "Rahul",
    "age": 22,
    "school": "ABC College",
    "email": "rahul@example.com",
    "password": "Rahul@123",
    "mobile": "9876543210"
}
```

Expected response structure:

```json
{
    "status": 201,
    "data": {
        "id": 1,
        "name": "Rahul",
        "age": 22,
        "school": "ABC College",
        "email": "rahul@example.com"
    },
    "msg": "Data Inserted"
}
```

The actual response currently contains the serialized Student entity, including its password and OTP fields. The example above is abbreviated.

**2. Register Multiple Students**

Endpoint:

`POST /saveall`

Request Body:

```json
[
    {
        "name": "Rahul",
        "age": 22,
        "school": "ABC College",
        "email": "rahul@example.com",
        "password": "Rahul@123",
        "mobile": "9876543210"
    },
    {
        "name": "Arun",
        "age": 23,
        "school": "XYZ College",
        "email": "arun@example.com",
        "password": "Arun@123",
        "mobile": "9876543211"
    }
]
```

**3. Retrieve All Students**

Endpoint:

`GET /findAll`

Returns the list of registered students.

**4. Retrieve Student by ID**

Endpoint:

`GET /find/1`

**5. Search Student by Name**

Endpoint:

`GET /findname/Rahul`

**6. Search Students by Age**

Endpoint:

`GET /findage/20`

Returns students whose age is greater than 20.

**7. Verify OTP**

Endpoint:

`GET /verify/1/123456`

Replace the ID and OTP with the actual student ID and generated OTP.

If the OTP matches, it is cleared from the database and the API returns:

```text
Email Verified Successfully
```

Otherwise:

```text
Email Not Verified Successfully
```

**8. Send Email**

Endpoint:

`GET /email?toEmail=rahul@example.com&otp=123456`

This endpoint sends an email containing the supplied OTP.

Note: The email endpoint currently accepts the OTP as a request parameter. It is a learning implementation, not a production-ready verification endpoint.

## OTP Verification Workflow

The individual student registration process includes email OTP verification.

```text
Client (Postman)
       |
       v
StudentController
       |
       v
StudentService
       |
       v
OtpUtil
       |
       v
Generate 6-Digit OTP
       |
       v
Save Student with OTP
       |
       v
MySQL Database
       |
       v
EmailService
       |
       v
Send OTP to Student Email
       |
       v
Student Receives OTP
       |
       v
Verify OTP using API
       |
       v
Check OTP
       |
       v
Clear OTP after successful verification
```

### OTP Implementation Details

1. When a student registers using `/save`, the service layer generates a six-digit OTP.
2. The generated OTP is assigned to the student object.
3. Student details and OTP are saved in the MySQL database.
4. The `EmailService` sends the OTP to the registered email address.
5. The student submits the OTP through the verification endpoint.
6. The service checks whether the submitted OTP matches the stored OTP.
7. If it matches, the OTP is set to `null` and the updated student record is saved.

**Important:** The current implementation uses Java's `Random` class for OTP generation and does not include OTP expiration, retry limits, or rate limiting.

## Database Configuration

This project uses MySQL as its relational database.

Spring Data JPA and Hibernate are used to perform database operations.

The following configuration is used in the project:

- Database: MySQL
- ORM: Hibernate
- DDL Auto: Update
- Database connectivity: MySQL Connector/J

The database configuration is maintained separately in `application-local.properties`.

### Local Configuration

Create the following file inside:

`src/main/resources/application-local.properties`

```properties
spring.application.name=SpringBoot_Student
server.port=2026

spring.datasource.url=jdbc:mysql://localhost:3306/student2?createDatabaseIfNotExist=true
spring.datasource.username=YOUR_DB_USERNAME
spring.datasource.password=YOUR_DB_PASSWORD

spring.jpa.hibernate.ddl-auto=update

# Email Configuration
spring.mail.host=smtp.gmail.com
spring.mail.port=587
spring.mail.username=YOUR_EMAIL
spring.mail.password=YOUR_APP_PASSWORD

spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true
```

Replace the database and email credentials with your own values.

The main `application.properties` file activates the local profile:

```properties
spring.profiles.active=local
```

**Security Note:** The `application-local.properties` file is excluded through `.gitignore` to prevent database credentials and email configuration from being uploaded to GitHub.

## How to Run the Project

### Prerequisites

Make sure the following are installed:

- Java JDK 21
- Eclipse IDE or another Java IDE
- MySQL Server
- Maven
- Postman

### Step 1: Clone the Repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

### Step 2: Open the Project

Import the cloned project into Eclipse as an existing Maven project.

### Step 3: Configure MySQL

Start your MySQL server and configure the database username and password in `application-local.properties`.

### Step 4: Configure Email

Configure your Gmail address and Gmail App Password in the local properties file if you want to use the email functionality.

### Step 5: Run the Application

Run the main class:

`SpringBootStudentApplication.java`

Alternatively, execute:

```bash
./mvnw spring-boot:run
```

On Windows:

```bash
mvnw.cmd spring-boot:run
```

### Step 6: Test Using Postman

Once the application starts, use:

`http://localhost:2026`

Append the relevant API endpoint to test the functionality.

Example:

`http://localhost:2026/findAll`

## Current Project Scope

This project currently focuses on understanding:

- Spring Boot application development.
- Layered architecture.
- REST API creation.
- Dependency Injection using `@Autowired`.
- Spring Data JPA and Hibernate.
- Entity mapping and repository operations.
- Custom query methods.
- Jakarta Bean Validation.
- Global exception handling.
- Email integration using JavaMailSender.
- OTP generation and verification.
- Generic response structures.

## Future Improvements

The following features can be considered for future development:

- Implement update and delete student operations.
- Improve exception handling for missing student records.
- Introduce Spring Security and authentication.
- Implement secure password hashing.
- Hide sensitive fields such as passwords and OTPs from API responses.
- Add OTP expiration and retry restrictions.
- Improve API response consistency.
- Add comprehensive unit and integration tests.
- Implement pagination and sorting.

## Learning Outcome

Through this project, I gained practical experience in developing backend applications using Spring Boot and understanding how controllers, services, repositories, entities, and utility classes work together.

I also explored database integration, request validation, exception handling, email services, and OTP verification as part of my Java Full Stack Development learning journey.

---

**Project Type:** Backend REST API

**Language:** Java

**Framework:** Spring Boot

**Database:** MySQL
