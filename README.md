# VoltGrid – Smart EV Charging & Slot Booking Microservices Platform

## Project Overview

VoltGrid is a microservices-based application designed to manage electric vehicle (EV) charging stations and slot bookings.

The platform allows users to manage their profiles and vehicles, explore charging stations, book charging slots, manage charging sessions, handle billing, and provide feedback.

The application is developed using Java and Spring Boot, following a microservices architecture in which each business functionality is handled by an independent service.

## Technology Stack

- **Programming Language:** Java 21+
- **Backend Framework:** Spring Boot 4.x
- **Microservices:** Spring Cloud
- **Service Discovery:** Netflix Eureka Server and Eureka Client
- **Inter-Service Communication:** OpenFeign
- **API Communication:** REST APIs
- **Database:** MySQL 8
- **Build Tool:** Maven

## Microservices Architecture

The application consists of one Eureka Discovery Server and seven independent business microservices.

| Component | Port | Responsibility |
|---|---:|---|
| Eureka Server | 8761 | Service registration and discovery |
| User Service | 8081 | User management |
| Vehicle Service | 8082 | Electric vehicle management |
| Station Service | 8083 | Charging station management |
| Slot Booking Service | 8084 | Charging slot booking |
| Charging Session Service | 8085 | Charging session management |
| Billing Service | 8086 | Billing and payment management |
| Feedback Service | 8087 | User feedback management |

## Key Features

- Independent microservices for different business functionalities.
- Service registration and discovery using Netflix Eureka.
- Inter-service communication using OpenFeign.
- RESTful API-based communication.
- Separate MySQL database for each microservice.
- DTO-based data transfer between services.
- Centralized exception handling within individual services.

## Architecture Principles

- Each microservice manages its own business logic and database.
- Services communicate with each other through REST APIs using OpenFeign.
- Eureka provides service discovery.
- No microservice directly accesses another microservice's database.
- Each service can be developed and maintained independently.

## Project Structure

```text
VoltGrid/
│
├── eureka-server/
├── user-service/
├── vehicle-service/
├── station-service/
├── slot-booking-service/
├── charging-session-service/
├── billing-service/
└── feedback-service/
```

## Learning Objectives

This project demonstrates practical implementation of:

- Microservices architecture using Spring Boot.
- Service discovery with Netflix Eureka.
- Inter-service communication using OpenFeign.
- REST API development.
- Database management using MySQL.
- Independent service design and development.

## Project Information

**Project Name:** VoltGrid – Smart EV Charging & Slot Booking Microservices Platform

**Architecture:** Microservices

**Backend:** Java, Spring Boot and Spring Cloud

**Database:** MySQL 8

**Communication:** REST APIs and OpenFeign

**Service Discovery:** Netflix Eureka
