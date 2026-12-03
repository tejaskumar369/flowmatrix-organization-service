# FlowMatrix – Organization Service

The Organization Service is a core microservice of the FlowMatrix platform. It manages organizations and provides REST APIs to create, retrieve, update, and delete organization records.

## Overview

FlowMatrix is a next-generation enterprise task and workflow management platform built using a microservices architecture.

The Organization Service is responsible for maintaining organization-level information.

## Technology Stack

- Java 21
- Spring Boot 4.2.0
- Spring Data JPA
- Spring Web MVC
- Spring Validation
- MySQL 8
- Maven
- Lombok
- Swagger / OpenAPI
- Spring Boot Actuator

## Service Configuration

| Property | Value |
|---|---|
| Service Name | organization-service |
| Port | 8088 |
| Database | flowmatrix_organization |
| API Base Path | /api/v1/organizations |

## Features

- Create an organization
- Retrieve all organizations
- Retrieve an organization by ID
- Update organization details
- Delete an organization
- Validate organization input
- Prevent duplicate organization names and codes
- Automatically maintain creation and update timestamps
- API documentation through Swagger UI
- Health monitoring through Spring Boot Actuator

## Project Structure

```text
organization-service/
├── src/
│   ├── main/
│   │   ├── java/com/flowmatrix/organization/
│   │   │   ├── config/
│   │   │   ├── controller/
│   │   │   ├── dto/
│   │   │   ├── entity/
│   │   │   ├── exception/
│   │   │   ├── repository/
│   │   │   ├── service/
│   │   │   └── OrganizationServiceApplication.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── application-example.properties
│   └── test/
├── pom.xml
├── .gitignore
└── README.md
```

## Database Configuration

Create the MySQL database:

```sql
CREATE DATABASE flowmatrix_organization;
```

Configure your local database credentials in:

`src/main/resources/application.properties`

For reference, see:

`application-example.properties`

Replace the placeholder username and password with your local MySQL credentials.

**Never commit your real database password to GitHub.**

## Running the Service

Make sure Java 21 and Maven are installed.

From the project directory, run:

```bash
mvn spring-boot:run
```

The service starts on:

`http://localhost:8088`

## API Endpoints

Base URL:

`http://localhost:8088/api/v1/organizations`

| Method | Endpoint | Description |
|---|---|---|
| POST | /api/v1/organizations | Create organization |
| GET | /api/v1/organizations | Retrieve all organizations |
| GET | /api/v1/organizations/{id} | Retrieve organization by ID |
| PUT | /api/v1/organizations/{id} | Update organization |
| DELETE | /api/v1/organizations/{id} | Delete organization |

## API Documentation

Swagger UI:

`http://localhost:8088/swagger-ui/index.html`

OpenAPI documentation:

`http://localhost:8088/v3/api-docs`

## Health Check

Check service health:

`http://localhost:8088/actuator/health`

## API Gateway Integration

The Organization Service is integrated with the FlowMatrix API Gateway.

Gateway URL:

`http://localhost:8080/api/v1/organizations`

Gateway Port: `8080`

Organization Service Port: `8088`

## Current Development Status

- [x] Spring Boot project setup
- [x] MySQL database integration
- [x] Organization entity and repository
- [x] Create organization API
- [x] Retrieve organizations API
- [x] Update organization API
- [x] Delete organization API
- [x] Input validation
- [x] Swagger integration
- [x] API Gateway integration
- [x] CRUD API testing

## Future Improvements

- Role-based access control
- Organization membership management
- Multi-tenant data isolation
- Soft deletion
- Pagination and sorting
- Audit logging
- Custom exception handling
- Event-driven integration with other microservices

---

**Project:** FlowMatrix  
**Module:** Organization Service  
**Architecture:** Microservices  
**Status:** Initial CRUD implementation completed