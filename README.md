<div align="center">

# ✈️ Fly Away — Travel API

**A flight booking REST API: search flights, register, authenticate and manage reservations.**
*API REST de reservas de vuelos: búsqueda, registro, autenticación y gestión de reservas.*

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-6DB33F?style=flat-square&logo=springboot&logoColor=white)
![Spring Security](https://img.shields.io/badge/Spring%20Security-6DB33F?style=flat-square&logo=springsecurity&logoColor=white)
![JWT](https://img.shields.io/badge/JWT-000000?style=flat-square&logo=jsonwebtokens&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=flat-square&logo=apachemaven&logoColor=white)

</div>

---

## 🌟 Overview

A layered Spring Boot service built around three aggregates — **User**, **Flight** and **Booking**. Authentication is stateless **JWT** validated by a servlet filter; passwords never leave the service in plain text. Every error surfaces through a single `@RestControllerAdvice`, so clients always get a consistent problem shape.

The matching web client lives in [**Fly_Away_Front**](https://github.com/Osomar1705/Fly_Away_Front).

---

## 🏗️ Structure

```
com.flyaway.travel/
├── controller/   # Auth · Flight · Booking · Cleanup + GlobalExceptionHandler
├── service/      # business rules (AuthService, FlightService, BookingService)
├── repository/   # Spring Data JPA repositories
├── model/        # User · Flight · Booking entities
├── dto/          # request/response contracts — entities never cross the wire
├── security/     # JwtService · JwtAuthenticationFilter · SecurityConfig · UserDetailsServiceImpl
└── config/       # AppConfig
```

**Why DTOs everywhere:** controllers speak `*Dto` only, so the JPA model can evolve without breaking the public contract.

---

## 🔌 Endpoints

| Method | Path | Description |
| --- | --- | --- |
| `POST` | `/auth/register` | Create an account |
| `POST` | `/auth/login` | Exchange credentials for a JWT |
| `GET` | `/flights` | List / search flights |
| `POST` | `/flights` | Create a flight |
| `POST` | `/bookings` | Book a seat (authenticated) |
| `GET` | `/bookings` | List the caller's bookings |

---

## 🚀 Quick start

```bash
./mvnw spring-boot:run      # http://localhost:8080
./mvnw test
./mvnw clean package
```

Configure the datasource and JWT secret in `src/main/resources/application.properties`.

---

## 🇪🇸 En español

Servicio Spring Boot en capas sobre tres agregados: **User**, **Flight** y **Booking**. La autenticación es **JWT sin estado**, validada por un filtro de servlet, y todos los errores pasan por un único `@RestControllerAdvice` para que el cliente siempre reciba la misma forma de respuesta.

Los controladores solo hablan DTOs, nunca entidades, así el modelo JPA puede cambiar sin romper el contrato público. El cliente web está en [Fly_Away_Front](https://github.com/Osomar1705/Fly_Away_Front).

Para correrlo: `./mvnw spring-boot:run`

---

<div align="center">

Built by [**Osmar Vilchez Aguirre**](https://github.com/Osomar1705) · UTEC 🇵🇪

</div>
