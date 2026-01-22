# Can't Spill the Beans - Bonus Point System

A reliable bonus point and discount system for a coffee shop, built with **Spring Boot**, **MariaDB**, and **Docker**.

## 📋 Prerequisites
- **Docker** and **Docker Compose** installed on your machine.
- No other local dependencies (Java, Maven) are required if you use Docker, as the build happens inside a container.

## 🚀 How to Run the Project

1.  **Open a terminal** in the root directory of this project (where `docker-compose.yaml` is located).
2.  **Run the following command** to build and start the system:
    ```bash
    docker compose up --build -d
    ```
    *   `--build`: Forces a rebuild of the server image.
    *   `-d`: Detached mode (runs in the background).

3.  **Wait a few moments** for the database to initialize and the server to start.
    *   Server API: `http://localhost:8000`
    *   Database: `localhost:3306`

## 🧪 How to Test It

### Automated Testing Script
I have included a script to automatically test the main flows (Create Coffee -> Register Member -> Purchase -> Redeem).
```bash
# Make the script executable (if not already)
chmod +x test_api.sh

# Run the script
./test_api.sh
```

### Manual Testing (cURL / Postman)

**1. Create a Coffee Item**
```bash
curl -X POST http://localhost:8000/coffees \
  -H "Content-Type: application/json" \
  -d '{"name": "Latte", "price": 150}'
```

**2. Register a Member**
```bash
curl -X POST http://localhost:8000/members \
  -H "Content-Type: application/json" \
  -d '{"memberId": "m1", "name": "Alice", "phone": "01700000000"}'
```

**3. Purchase Coffee**
*Note: 1 point is earned for every 50 Taka spent.*
```bash
# Purchase 1 Latte (150 Taka) -> Earns 3 Points
curl -X POST http://localhost:8000/purchase \
  -H "Content-Type: application/json" \
  -d '{"memberId": "m1", "coffeeId": "<coffee_id_from_step_1>", "quantity": 1}'
```

**4. Redeem Points**
*Note: 1 Point = 1 Taka discount.*
```bash
curl -X POST http://localhost:8000/members/m1/redeem \
  -H "Content-Type: application/json" \
  -d '{"pointsToUse": 3, "price": 150}'
```

## 📂 Project Structure

```
.
├── database
│   └── Init.sql          # SQL script to create tables on startup
├── docs
│   └── database
│       └── schemas.md    # Database schema documentation
├── server                # Spring Boot Backend
│   ├── Dockerfile        # Docker build instructions
│   ├── pom.xml           # Maven dependencies
│   └── src               # Java Source Code
├── docker-compose.yaml   # Orchestrates Server + DB
├── test_api.sh           # Testing script
└── README.md             # This file
```

## 🛑 Stopping the Project
To stop the containers:
```bash
docker compose down
```
If you want to clear the database data as well (start fresh next time):
```bash
docker compose down -v
```
