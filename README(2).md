# Portfolio Attribution API

## Overview

REST API built with Java 21 and Spring Boot 3 to calculate portfolio
performance attribution.

## Features

-   Layered Architecture
-   Weight validation (99%-101%)
-   Primary/Fallback pricing
-   Idempotent requests using requestId cache
-   Global exception handling
-   JUnit 5 + Mockito tests

## Project Structure

-   controller
-   service
-   validation
-   repository
-   dto
-   enums
-   exception

## Endpoint

POST /api/performance/attribution

## Build

``` bash
mvn clean install
mvn spring-boot:run
```

Server: http://localhost:8080
