---
description: Steps to synchronize and transform player match data from Riot API in League-Stats API.
---

# /sync_matches Workflow

1. **Summoner Retrieval**: Verify if the `puuid` exists in the local database.
2. **Match ID Retrieval**: Call Riot's Match-V5 endpoint to get the last 20 match IDs for the region.
3. **Duplicate Filter**: Compare Riot's IDs with existing `match_id` in our `MatchRecord` table.
4. **Detailed Sync**: For each new ID:
    - Call Riot Match Detail endpoint.
    - Transform response to `MatchRecordDTO`.
    - Persist to database.
5. **Result Summary**: Return the count of newly synced matches.
