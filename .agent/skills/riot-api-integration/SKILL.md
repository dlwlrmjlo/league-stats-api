---
name: Riot API Integration Expert
description: Expert guidance on interacting with Riot Games API, handling rate limits, regions, and data transformation for League-Stats.
---

# Riot API Integration Expert Skill

## API Fundamentals
- **Riot Clusters**:
    - `AMERICAS`: `la1`, `la2`, `na1`, `br1`.
    - `EUROPE`: `euw1`, `eune1`, `tr1`, `ru`.
    - `ASIA`: `kr`, `jp1`.
- **Riot Proxies**: Map region IDs (e.g., `la2`) to their corresponding regional hub (e.g., `americas.api.riotgames.com`).

## Data Handling
1. **Puuid**: Always use the Global Unique Identifier (`puuid`) for player tracking.
2. **Rate Limiting**: Riot uses Header-based rate limits. Use WebClient with retry patterns.
3. **Data Transformation**: Filter Riot's massive JSON responses into our internal `MatchRecord` structure immediately in the Integration layer.

## Endpoints
- **Account-V1**: Get PUUID from `gameName/tagLine`.
- **Summoner-V4**: Get Profile info from PUUID.
- **Match-V5**: Get match history and match details.
