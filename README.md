# LostAndFound-Portal
Campus Lost and Found Portal. 
## Tech Stack
- Java
- Spring Boot
- MySQL
- Postman (for API testing)


## Features

- [x] Found item: create, list, get by id, update, delete
- [x] Lost item: create, list, get by id, update, delete
- [x] Global Exception Handling
- [ ] Login and registration
- [ ] Search by keyword, category and location
- [ ] Claim workflow (submit, approve, reject)

## API endpoints

### Found items

| Method | URL | What it does |
|---|---|---|
| POST | /api/v1/found-items | Create a found item |
| GET | /api/v1/found-items | List all found items |
| GET | /api/v1/found-items/{id} | Get one found item |
| PUT | /api/v1/found-items/{id} | Update a found item |
| DELETE | /api/v1/found-items/{id} | Delete a found item |

### Lost items

| Method | URL | What it does |
|---|---|---|
| POST | /api/v1/lost-items | Create a lost item |
| GET | /api/v1/lost-items | List all lost items |
| GET | /api/v1/lost-items/{id} | Get one lost item |
| PUT | /api/v1/lost-items/{id} | Update a lost item |
| DELETE | /api/v1/lost-items/{id} | Delete a lost item |

## How to run

1. Create a MySQL database named `lostfound_db`.
2. Copy your database settings into `src/main/resources/application.properties`.
3. Run `LostAndFoundApplication` from IntelliJ.
