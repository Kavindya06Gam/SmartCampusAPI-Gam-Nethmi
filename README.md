# Smart Campus: Sensor & Room Management API

**Module:** Client-Server Architectures (5COSC022W)  
**Lead Architect:** Kavindya Nethmi

## 1. Project Overview

The **Smart Campus API** is a robust RESTful web service built with **JAX-RS** (Jersey) and Maven. It manages a campus-wide network of Rooms and IoT Sensors, maintaining data consistency through a hierarchical resource model and a centralized, thread-safe in-memory DataStore.

## 2. Technical Architecture

- **Framework:** JAX-RS (Jakarta RESTful Web Services)
- **Deployment:** Apache Tomcat 9.0
- **Data Management:** Singleton pattern with `ConcurrentHashMap` and `synchronizedList` to ensure thread safety without external database dependencies.
- **Observability:** Custom `ContainerRequestFilter` and `ContainerResponseFilter` for automated logging.

## 3. Setup & Build Instructions

1. **Prerequisites:** Ensure JDK 11 and Maven are installed.
2. **Build:** Run `mvn clean package` in the project root.
3. **Deploy:** Copy `target/SmartCampusAPI.war` to your Tomcat `webapps` folder.
4. **Endpoint:** Access the API at `http://localhost:8080/SmartCampusAPI/api/v1`

## 4. Sample cURL Commands

Note for Markers: The following commands are formatted for Windows Command Prompt (CMD). If testing on Linux, macOS, or Bash, replace \" with " and use single quotes for the data payload.

### A. API Discovery

`curl.exe -i -X GET http://localhost:8080/SmartCampusAPI/api/v1/`

### B. Retrieve All Rooms

`curl.exe -i -X GET http://localhost:8080/SmartCampusAPI/api/v1/rooms`

### C. Register a New Sensor (Linked to Room)

`curl.exe -i -X POST http://localhost:8080/SmartCampusAPI/api/v1/sensors -H "Content-Type: application/json" -d "{\"id\": \"TEMP-01\", \"type\": \"Temperature\", \"roomId\": \"LIB-301\"}"`

### D.Post a Reading (Sub-Resource Side Effect)

`curl.exe -i -X POST http://localhost:8080/SmartCampusAPI/api/v1/sensors/TEMP-01/readings -H "Content-Type: application/json" -d "{\"value\": 24.5}"`

### E.Filter Sensors by Type (Query Parameters)

`curl.exe -i -X GET http://localhost:8080/SmartCampusAPI/api/v1/sensors?type=Temperature`
