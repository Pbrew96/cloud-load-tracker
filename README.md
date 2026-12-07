# Cloud Load Tracker

Cloud Load Tracker is a simple web application I developed using Java, Spring Boot, and MySQL for my cloud computing course at Grand Canyon University. The application is designed to track delivery loads and their current statuses. It will also be used to test deploying applications to different cloud platforms throughout the course.

## Features

- View a list of delivery loads
- Add new loads with a load number, origin, and destination
- View individual load details
- Update a load's status (Scheduled, In Transit, or Delivered)
- Delete existing loads
- Store and retrieve load information using MySQL
- Responsive user interface using Bootstrap

## Technologies Used

- Java
- Spring Boot
- Spring JDBC
- MySQL
- Thymeleaf
- Bootstrap 5
- SLF4J Logging
- Maven
- Git and GitHub

## Application Structure

The application uses a layered design to separate different responsibilities.

- **LoadController:** Handles incoming requests and page navigation.
- **LoadService:** Handles application operations and communicates with the database using Spring JDBC.
- **Load:** Represents an individual delivery load.
- **Thymeleaf Templates:** Display load information and provide forms for user interaction.

## Database Design

The application uses a MySQL database named `cloud_load_tracker` with one table called `driver_loads`.

| Column | Data Type | Description |
|---|---|---|
| id | BIGINT | Primary key |
| load_number | VARCHAR(30) | Unique load number |
| origin | VARCHAR(100) | Starting location |
| destination | VARCHAR(100) | Delivery destination |
| status | VARCHAR(20) | Current delivery status |

## Running the Application Locally

1. Install Java, MySQL, and a Java IDE such as Eclipse.
2. Create a MySQL database named `cloud_load_tracker`.
3. Create the `driver_loads` table using the database schema included with the project, if available.
4. Configure the MySQL connection in `src/main/resources/application.properties`.
5. Run `CloudLoadTrackerApplication.java` as a Spring Boot application.
6. Open `http://localhost:8080/loads` in a web browser.

## Project Purpose

The main goal of this project is to build a small application that supports all four CRUD operations (Create, Read, Update, and Delete). Rather than developing a complicated system, I wanted to create something that would be easy to maintain and eventually deploy to different cloud platforms.

I chose a load tracking application because I currently work as a logistics coordinator and am familiar with how delivery loads are managed. This project allows me to use some of that experience while continuing to learn Spring Boot, database integration, and cloud computing.

## Future Development

The application currently runs locally. Future coursework will focus on deploying it to cloud platforms and learning more about cloud infrastructure, application availability, and monitoring.

## Author

Patrick Brewster  
Grand Canyon University  
Software Development Program
