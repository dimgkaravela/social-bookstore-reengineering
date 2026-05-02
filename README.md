# Social Bookstore Reengineering

Spring Boot web application for an online social bookstore, developed as a software reengineering project.

The application allows users to exchange used books for free. Users can create profiles, offer books, search for available books, receive recommendations, request books from other users, and manage book request workflows.

## Overview

This project was developed for the **Software Development II** course at the University of Ioannina.

The goal of the project was to analyze and reengineer a legacy Spring Boot application in order to improve its maintainability, extensibility, and responsibility distribution.

The reengineering process focused on:

- separating business logic from controller logic
- splitting large controllers into smaller controllers
- moving functionality into service classes
- improving responsibility distribution
- reducing duplicate code
- applying design patterns for extensibility
- implementing missing user stories

## Features

- User registration and login
- User profile creation and management
- Add book offers
- Browse personal book offers
- Search for available book offers
- Request books from other users
- Browse book requests
- Accept book requests
- Remove book offers
- Remove book requests
- Receive book recommendations

## Search and Recommendation

The application supports multiple search and recommendation strategies.

### Search Strategies

- Exact search by title and authors
- Approximate search
- Category and title search

### Recommendation Strategies

- Recommendations based on favorite authors
- Recommendations based on favorite categories
- Combined author and category recommendations
- Recommendations based on most requested books

The search and recommendation logic is implemented using strategy-based design, making the application easier to extend with new algorithms.

## Reengineering Work

The legacy application contained a controller with too many responsibilities. During reengineering, the controller logic was split into smaller controllers, such as:

- `UserProfileController`
- `BookOffersController`
- `BookRequestController`
- `BookSearchController`
- `BookRecommendationsController`

Business logic was moved to service classes, such as:

- `UserProfileService`
- `BookOfferService`
- `RequestService`
- `SearchService`
- `RecommendationService`

This improves separation of concerns and makes the project easier to maintain and test.

## Architecture

The project follows a layered Spring Boot MVC architecture.

```text
social-bookstore-reengineering/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── myy803/socialbookstore/
│   │   │       ├── config/
│   │   │       ├── controllers/
│   │   │       ├── datamodel/
│   │   │       ├── formsdata/
│   │   │       ├── mappers/
│   │   │       └── services/
│   │   └── resources/
│   │       ├── templates/
│   │       ├── static/
│   │       └── application.properties
│   └── test/
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```
## Main Layers
- controllers: handle HTTP requests and return views
- services: contain business logic
- mappers: Spring Data JPA repositories for database access
- datamodel: domain entities and strategy classes
- formsdata: DTO classes used for form/view data transfer
- templates: Thymeleaf HTML templates
- config: Spring Security and MVC configuration

## Technologies
- Java 17
- Spring Boot
- Spring MVC
- Spring Security
- Spring Data JPA
- Thymeleaf
- Maven
- MySQL
- JUnit
- Mockito
