# Hospital Doctor JPA

A RESTful healthcare application built with Java 17, Spring Boot 3.3.5, Spring Data JPA, and an in-memory H2 database. The application manages hospitals, departments, and doctors, including the relationships between them and experience-based doctor searches.

## Features

- Create a hospital and assign existing departments to it
- Retrieve departments belonging to a hospital
- Retrieve doctors belonging to a department
- Find doctors with experience greater than a specified number of years
- Use JPA repositories for persistence and custom JPQL queries
- Handle missing records with `ResourceNotFoundException`

## Technology Stack

- Java 17
- Spring Boot 3.3.5
- Spring Web
- Spring Data JPA
- Hibernate
- H2 Database
- Maven
- JUnit 4 and Mockito

## Project Structure

```text
src/main/java/com/company/healthcare
├── HealthCareApplication.java
├── controller/
│   └── HealthCareController.java
├── dto/
│   └── CreateHospitalRequest.java
├── entity/
│   ├── Hospital.java
│   ├── Department.java
│   └── Doctor.java
├── repository/
│   ├── HospitalRepository.java
│   ├── DepartmentRepository.java
│   └── DoctorRepository.java
├── service/
│   ├── HealthCareService.java
│   └── HealthCareServiceImpl.java
└── exception/
    └── ResourceNotFoundException.java
```

## Data Model

### Hospital

- `id`: generated primary key
- `name`: hospital name
- `departments`: one-to-many relationship with departments

### Department

- `id`: generated primary key
- `name`: department name
- `doctors`: one-to-many relationship with doctors

### Doctor

- `id`: generated primary key
- `name`: doctor name
- `specialty`: medical specialty
- `yearOfExperience`: years of professional experience
- `department`: many-to-one relationship with a department

## Prerequisites

- JDK 17 or later
- Maven 3.8 or later
- A compatible IDE, such as IntelliJ IDEA, Eclipse, or VS Code

## Getting Started

1. Clone the repository:

   ```bash
   git clone https://github.com/ShubhamKapse123/hospital-doctor-jpa.git
   cd hospital-doctor-jpa
   ```

2. Build the application:

   ```bash
   mvn clean package
   ```

3. Run the application:

   ```bash
   mvn spring-boot:run
   ```

The application starts on `http://localhost:8080` by default.

## Database

The application uses H2 through Spring Boot's default embedded database configuration unless external datasource properties are added. Database data is temporary and is not retained after the application stops.

The only application property currently configured is:

```properties
server.port=8080
```

The application does not include database seed data or standalone create endpoints for departments and doctors. Department and doctor records must be inserted through test setup or an available database initialization/configuration mechanism before calling the related endpoints.

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/hospitals` | Create a hospital and assign existing departments |
| `GET` | `/hospitals/{hospitalId}/departments` | Get departments assigned to a hospital |
| `GET` | `/hospital/{departmentId}/doctors` | Get all doctors in a department |
| `GET` | `/department/{departmentId}/doctors?yearOfExperience={years}` | Get doctors with experience strictly greater than `years` |

### Create a Hospital

**Request**

```http
POST /hospitals
Content-Type: application/json

{
  "name": "City Hospital",
  "departmentIds": [1, 2]
}
```

**Response**

```http
HTTP/1.1 201 Created
Content-Type: application/json
```

```json
{
  "id": 1,
  "name": "City Hospital",
  "departments": [
    {
      "id": 1,
      "name": "Cardiology"
    }
  ]
}
```

### Get Departments for a Hospital

```http
GET /hospitals/1/departments
```

### Get Doctors for a Department

```http
GET /hospital/1/doctors
```

### Get Doctors by Minimum Experience

The experience filter is strict: `yearOfExperience` must be greater than the supplied value.

```http
GET /department/1/doctors?yearOfExperience=5
```

A negative experience value is rejected with an `IllegalArgumentException`. Missing hospitals, departments, or doctors can result in `ResourceNotFoundException`.

## Running Tests

Run the complete test suite with:

```bash
mvn test
```

The tests cover:

- Controller request and response behavior
- Hospital and department assignment
- JPA relationships and repository queries
- Strict experience filtering
- Missing and invalid resource handling

## Build and Run From a JAR

```bash
mvn clean package
java -jar target/healthcare-0.0.1-SNAPSHOT.jar
```
