---
description: Workflow for creating new backend features with proper architecture in League-Stats API.
---

# /feature_setup Workflow

1. **Entity Definition**: Create the JPA Entity in `com.leaguestats.api.entities`.
2. **Repository Creation**: Create the Spring Data Interface in `com.leaguestats.api.repositories`.
3. **DTO Creation**: Create the input/output DTOs in `com.leaguestats.api.dtos`.
4. **Service Logic**: Implement the business rules in `com.leaguestats.api.services`.
5. **Controller Mapping**: Expose the endpoints in `com.leaguestats.api.controllers`.
6. **Integration (Optional)**: If calling Riot, update `com.leaguestats.api.integrations.riot`.
7. **Mapping**: Create/Update MapStruct mapper in `com.leaguestats.api.mappers`.
8. **Verification**: Run `mvn test` to ensure logic is correct.
