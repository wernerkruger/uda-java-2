# ND035-P02-VehiclesAPI-Project

Project repository for JavaND Project 2, where students implement a Vehicles API using Java and Spring Boot that can communicate with separate location and pricing services.

## Instructions

Check each component to see its details and instructions. For full operation, run services in this order:

1. **Eureka Server** (port 8761) – run first so other services can register
2. **Boogle Maps** (port 9191)
3. **Pricing Service** (port 8082)
4. **Vehicles API** (port 8080)

- [Vehicles API](vehicles-api/README.md)
- [Pricing Service](pricing-service/README.md)
- [Boogle Maps](boogle-maps/README.md)
- [Eureka Server](eureka-server/) – service discovery (run first)

## Dependencies

The project requires the use of Maven and Spring Boot, along with Java v11.
