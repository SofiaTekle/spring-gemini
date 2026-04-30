# Spring Boot Google Gemini App

A simple Spring Boot application that integrates with Google Gemini API,
allowing users to ask questions, receive AI-generated answers,
and store the results in a PostgreSQL database.
Built as part of a backend development course project.

## Features

* Ask questions via a web interface
* Send requests to Google Gemini API
* Display AI-generated answers
* Save each question and answer in a database
* View history of all previous questions and answers

## Tech Stack

* Java 17
* Spring Boot
* Spring Web (WebClient)
* Spring Data JPA
* Thymeleaf
* PostgreSQL
* Tailwind CSS

## How it works

1. User enters a question in the input field
2. The controller sends the question to the service layer
3. The service makes an HTTP POST request to Google Gemini API
4. The response is parsed from JSON
5. The question and answer are saved in the database
6. The answer is displayed on the webpage

## Setup

### 1. Clone the repository

```bash
git clone https://github.com/SofiaTekle/spring-gemini.git
cd spring-gemini
```

### 2. Set environment variables

Create the following environment variables in your IDE:

```text
GOOGLE_API_KEY=your_api_key_here
DB_URL=your_database_url
DB_USERNAME=your_username
DB_PASSWORD=your_password
```

### 3. Run the application

Start the application from IntelliJ or using:

```bash
mvn spring-boot:run
```

Open in browser:

```text
http://localhost:8080
```

## Endpoints

* `/` → Main page (ask questions)
* `/ask?prompt=...` → Send question
* `/history` → View saved questions and answers

## Database

The application uses PostgreSQL.

Tables are automatically created using:

```properties
spring.jpa.hibernate.ddl-auto=update
```

## Notes

* No API keys or sensitive data are stored in the repository
* All credentials are handled via environment variables

---
