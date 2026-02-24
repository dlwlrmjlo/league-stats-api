---
name: Context7 MCP Rule
description: Always use the Context7 MCP server when foundational planning or architecture decisions are being made.
---

# Context7 MCP Rule

## Objective
Whenever starting to plan or design fundamental architecture, new features, or making foundational choices for the application, you must consult the Context7 MCP server first.

## Trigger Conditions
- Planning a new module or feature implementation.
- Establishing core patterns (e.g., authentication, database access).
- Deciding which specific library/dependency versions to use.

## Action Details
- Request the latest framework documentation and best practices via `@mcp:context7:`.
- Ensure that the project architecture aligns with the most current recommended patterns for Spring Boot 3.x and Java 21, verifying findings against Context7 instead of relying solely on general knowledge.
- Reference the updated documentation gathered from Context7 when explaining architectural choices to the user.
