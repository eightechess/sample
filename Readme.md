# Sample Spring Boot Endpoints

This document lists available application and actuator endpoints for the local Spring Boot service running on **http://localhost:8080**.

---

## Actuator Endpoints

### Base Actuator Endpoint

Lists all exposed actuator endpoints.

---

```md
# Spring Boot Local Endpoints

Base URL: http://localhost:8080

---

## Endpoints

### Actuator
GET http://localhost:8080/actuator  
Lists all exposed actuator endpoints.

### Health
GET http://localhost:8080/actuator/health  
Returns application health status.

Example response:
{
  "status": "UP"
}

### Metrics
GET http://localhost:8080/actuator/metrics  
Lists all available Micrometer metrics.

Example:
GET http://localhost:8080/actuator/metrics/http.server.requests

### Weather
GET http://localhost:8080/weather/dallas  
Sample application endpoint used to demonstrate external calls, metrics, and tracing.

---

## Actuator Configuration (example)

management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics

---

All endpoints can be tested directly in a browser or via curl.
```
