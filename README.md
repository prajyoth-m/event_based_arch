# Event-Based Architecture Project

![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.0.2-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![Spring Cloud](https://img.shields.io/badge/Spring_Cloud-2025.1.0-6DB33F?style=for-the-badge&logo=spring&logoColor=white)
![Java](https://img.shields.io/badge/Java-17-007396?style=for-the-badge&logo=openjdk&logoColor=white)
![React](https://img.shields.io/badge/React-19-61DAFB?style=for-the-badge&logo=react&logoColor=black)
![TypeScript](https://img.shields.io/badge/TypeScript-5.x-3178C6?style=for-the-badge&logo=typescript&logoColor=white)
![Material UI](https://img.shields.io/badge/MUI-v7-007FFF?style=for-the-badge&logo=mui&logoColor=white)
![Vite](https://img.shields.io/badge/Vite-7.x-646CFF?style=for-the-badge&logo=vite&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8.x-4479A1?style=for-the-badge&logo=mysql&logoColor=white)

This repository contains a microservices-based application with a React frontend and Spring Boot backend services.

## Project Structure

```text
event_based_arch/
├── BE/                       # Backend Microservices
│   ├── admin-service/        # Administrative Functions
│   ├── booking-service/      # Booking Management
│   ├── discovery-service/    # Eureka Discovery Server
│   ├── gateway-service/      # API Gateway (Discovery Client)
│   ├── login-service/        # Auth & User Management
│   └── search-service/       # Search & Discovery
├── FE/                       # Frontend Applications
│   ├── React/
│   │   └── booking-system/   # React-based Frontend
│   └── ...                   # Other FE frameworks
└── README.md                 # Project Overview (this file)
```

## Backend Services

All backend services are built with **Spring Boot 4.0.2** and **Spring Cloud 2025.1.0 (Oakwood)**.

### [Discovery Service](file:///c:/Users/Prajyoth/Documents/GitHub/event_based_arch/BE/discovery-service)
- **Port:** 8761
- **Role:** Eureka Server for service registration and discovery.

### [Gateway Service](file:///c:/Users/Prajyoth/Documents/GitHub/event_based_arch/BE/gateway-service)
- **Port:** 8080
- **Role:** API Gateway for routing requests. Acts as a Discovery Client.

### [Login Service](file:///c:/Users/Prajyoth/Documents/GitHub/event_based_arch/BE/login-service)
- **Port:** 2222
- **Role:** [IAM] User authentication, authorization (OAuth2), and profile management.

### [Admin Service](file:///c:/Users/Prajyoth/Documents/GitHub/event_based_arch/BE/admin-service)
- **Role:** Handles administrative and management operations.

### [Booking Service](file:///c:/Users/Prajyoth/Documents/GitHub/event_based_arch/BE/booking-service)
- **Role:** Manages booking creation, updates, and tracking.

### [Search Service](file:///c:/Users/Prajyoth/Documents/GitHub/event_based_arch/BE/search-service)
- **Role:** Provides search capabilities across the system.

---

## Frontend Application

### [Booking System](file:///c:/Users/Prajyoth/Documents/GitHub/event_based_arch/FE/React/booking-system)
- **Technologies:** React 19, Vite, Material UI (MUI) v7, TypeScript, React Router 7.
- **Responsibilities:** Interactive user interface for managing bookings and user authentication.

---

## Getting Started

### Prerequisites
- Java 17+
- Node.js (for frontend)
- MySQL (for login-service)

### Running the Services
1. **Start Discovery Service:** Navigate to `BE/discovery-service` and run `.\mvnw.cmd spring-boot:run`.
2. **Start Other Backend Services:** Navigate to each folder in `BE/` and run `.\mvnw.cmd spring-boot:run`.
3. **Start Frontend:** Navigate to `FE/React/booking-system/` and run `npm install` followed by `npm run dev`.
