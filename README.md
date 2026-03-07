# GitHub Access Report Service

This project is a Spring Boot application that connects to the GitHub API and generates a report showing which users have access to which repositories.

The service retrieves repositories for a GitHub user account, fetches collaborators for each repository, and produces an aggregated access report mapping users to the repositories they can access.

---

## Problem Overview

Organizations and teams often need visibility into repository access. This service connects to the GitHub API to determine which users have access to which repositories and provides an aggregated report through a REST API.

---

## Features

- GitHub API authentication using Personal Access Token
- Retrieve repositories for a GitHub user
- Retrieve collaborators for each repository
- Generate aggregated access report
- REST API endpoint returning JSON response
- Clean layered architecture
- Global error handling

---

## Tech Stack

- Java
- Spring Boot
- Maven
- GitHub REST API
- Jackson JSON Parser

---

## Project Structure

src/main/java/com/example/demo

controller  
GithubController.java

service  
GithubService.java

client  
GithubClient.java

model  
UserAccess.java

exception  
GlobalExceptionHandler.java

---

## How to Run the Project

### 1 Clone the repository

git clone https://github.com/SonuSonu321/github-access-report.git

### 2 Navigate to project directory

cd github-access-report

### 3 Configure GitHub Token

Open the file:

src/main/resources/application.properties

Add your GitHub Personal Access Token:

github.token=YOUR_GITHUB_TOKEN

---

### 4 Run the Application

Run using Maven:

mvn spring-boot:run

or run the Spring Boot application:

DemoApplication.java

---

## API Endpoint

Generate GitHub access report:

GET /github/report/{username}

Example request:

http://localhost:8080/github/report/SonuSonu321

---

## Example Response

This response shows which repositories each user has access to.

---
[
{
"username": "SonuSonu321",
"repositories": [
"food-delivery-system",
"github-access-report"
]
}
]

## Authentication

GitHub authentication is implemented using a Personal Access Token (PAT).

The token is included in the API request header:

Authorization: Bearer YOUR_GITHUB_TOKEN

---

## Scalability Considerations

The system is designed to support:

- 100+ repositories
- 1000+ users with repository access

Performance is improved by using parallel processing when retrieving repository collaborator information.

---

## Error Handling

A global exception handler is implemented to provide consistent error responses and handle GitHub API failures.

---

## Design Decisions

- Layered architecture (controller, service, client)
- Separation of concerns for maintainability
- GitHub REST API used for repository and collaborator data
- Aggregated mapping of users to repositories
- JSON output format for API responses

---

## GitHub Repository

Project repository:

https://github.com/SonuSonu321/github-access-report

---

## Author

Sonu Sah
