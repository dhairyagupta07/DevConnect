# API Request Checklist

Set `baseUrl=http://localhost:8080`.

## Developer

- [ ] POST create Developer (201).
- [ ] POST duplicate email/phone (409 or conflict response).
- [ ] GET list Developers (200).
- [ ] GET Developer by ID (200).
- [ ] GET unknown Developer ID (404).
- [ ] PUT Developer (200).
- [ ] PATCH one field; confirm untouched fields remain unchanged (200).
- [ ] PATCH required field null (400).
- [ ] PATCH nullable URL null (200; field cleared).
- [ ] GET Developer search matching skill (200).
- [ ] GET Developer search nonmatching skill (200 empty or documented not-found behavior).

## Project

- [ ] POST create Project with owner ID and tech-stack IDs (201).
- [ ] POST with unknown owner or skill ID (404/400).
- [ ] GET list Projects (200).
- [ ] GET Project by ID (200).
- [ ] GET unknown Project ID (404).
- [ ] PUT Project (200).
- [ ] PATCH one field; confirm untouched fields remain unchanged (200).
- [ ] PATCH required field null (400).
- [ ] GET Project skill search matching (200).
- [ ] GET Project skill search nonmatching (200 empty or documented not-found behavior).
- [ ] GET projects by developer (200).

## Persistence

- [ ] Restart application and retrieve previously created records.
