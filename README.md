# Employee Management REST API

A RESTful Employee Management API developed using **Spring Boot**. This project provides CRUD operations for managing employee records with Spring Web, Spring Data JPA, MySQL database integration, DTO-based data transfer, and validation.

## Project Overview

The Employee Management REST API allows users to create, retrieve, update, and delete employee information through RESTful endpoints.

## Technologies Used

* Java
* Spring Boot
* Spring Web
* Spring Data JPA
* Hibernate
* MySQL
* Maven
* Lombok
* Jakarta Bean Validation

## Features

* Create a new employee
* Retrieve all employees
* Retrieve employee details by ID
* Update employee information
* Delete an employee
* DTO-based request and response handling
* Input validation using Jakarta Validation
* Proper HTTP status code handling
* MySQL database connectivity

## Project Structure

```
src/main/java/com/example/employee_management

├── controller
│   └── EmployeeController.java
│
├── dto
│   └── EmployeeDTO.java
│
├── entity
│   └── Employee.java
│
├── repository
│   └── EmployeeRepository.java
│
├── service
│   └── EmployeeService.java
│
└── EmployeeManagementApplication.java
```

## API Endpoints

| HTTP Method | Endpoint              | Description        | Status Code    |
| ----------- | --------------------- | ------------------ | -------------- |
| POST        | `/api/employees`      | Create employee    | 201 Created    |
| GET         | `/api/employees`      | Get all employees  | 200 OK         |
| GET         | `/api/employees/{id}` | Get employee by ID | 200 OK         |
| PUT         | `/api/employees/{id}` | Update employee    | 200 OK         |
| DELETE      | `/api/employees/{id}` | Delete employee    | 204 No Content |

## Sample Request

### Create Employee

**POST**

```
http://localhost:8080/api/employees
```

Request Body:

```json
{
    "name": "Teja Siddha",
    "email": "teja@example.com",
    "department": "Computer Science",
    "salary": 50000
}
```

## Validation

The application validates employee data using:

* `@NotBlank` - Ensures required fields are not empty
* `@Email` - Validates email format
* `@Positive` - Ensures salary is greater than zero

## Database Configuration

Configure MySQL details in:

```
src/main/resources/application.properties
```

Example:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/employee_db
spring.datasource.username=root
spring.datasource.password=your_password
```

## Running the Application

Clone the repository:

```bash
git clone https://github.com/Tejaswini2404/employee-management.git
```

Navigate to the project folder:

```bash
cd employee-management
```

Run the application:

```bash
mvn spring-boot:run
```

The API will start at:

```
http://localhost:8080
```

## Testing

The API can be tested using:

* Postman
* Curl commands

## Author

**Tejaswini2404**

## License

This project is created for learning and demonstration purposes.
