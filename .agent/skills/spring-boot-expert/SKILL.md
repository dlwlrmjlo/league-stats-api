---
name: Spring Boot 3 Expert
description: Guidelines for building robust Spring Boot 3 services with Java 21, JPA, and hexagonal/N-layer architecture for League-Stats.
---

# Spring Boot 3 Expert Skill

## Core Standards
- **Java 21**: Utilize modern features like Records and Pattern Matching.
- **Spring Boot 3.x**: Follow the latest security and configuration standards.
- **Package Structure**: Use `com.leaguestats.api.*`.
- **N-Layer Architecture**:
    - `Controller`: Request mapping and validation.
    - `Service`: Business logic and transaction management.
    - `Repository`: Data persistence logic.
    - `Entity`: Database mapping (JPA).
    - `DTO`: Data transfer between layers.

## Implementation Rules
1. **Lombok & MapStruct**: Mandatory use to reduce boilerplate.
    - `@Data` for entities ONLY if JPA allows; otherwise use `@Getter`/`@Setter` and `@NoArgsConstructor`.
    - MapStruct interfaces for DTO-Entity conversion.
2. **WebClient (Reactive)**: Use for all external API calls (Riot API).
3. **Error Handling**: Use `@ControllerAdvice` for global exception handling.
4. **Validation**: Use `jakarta.validation.constraints`.

## Best Practices
- Keep services stateless.
- Use `UUID` for all IDs.
- Define business-specific exceptions.
