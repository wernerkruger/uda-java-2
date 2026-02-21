# Eureka Server

Service discovery server for the Vehicles API project. The Pricing Service and Vehicles API register with this server.

## Build

```bash
mvn clean package
```

## Run

```bash
java -jar target/eureka-server-0.0.1-SNAPSHOT.jar
```

Runs on **port 8761** by default. Dashboard: http://localhost:8761

Start the Eureka server before starting the Pricing Service and Vehicles API.
