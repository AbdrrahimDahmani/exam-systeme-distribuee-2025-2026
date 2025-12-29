# Conference Management System

A distributed microservices application built with Event Sourcing and CQRS patterns using Axon Framework, Spring Cloud, Kafka, and Keycloak for security.

## Architecture

## Domain Model

### Entities

**Keynote**

- `id`: String (UUID)
- `name`: String
- `firstName`: String
- `email`: String
- `function`: String

**Conference**

- `id`: String (UUID)
- `title`: String
- `type`: Enum (ACADEMIC, COMMERCIAL)
- `date`: LocalDate
- `duration`: Integer
- `registeredCount`: Integer
- `score`: Double

**Review**

- `id`: String (UUID)
- `conferenceId`: String
- `date`: LocalDate
- `text`: String
- `stars`: Integer (1-5)

## Quick Start

### Prerequisites

- Java 17+
- Maven 3.8+
- Docker & Docker Compose

### Option 1: Docker Compose (Recommended)

Start all services with Docker Compose:

```bash
# Build and start all services
docker-compose up -d

# View logs
docker-compose logs -f

# Stop all services
docker-compose down
```

### Option 2: Local Development

1. Start Infrastructure Services

```bash
# Start MySQL, Axon Server, Kafka, Keycloak
docker-compose up -d mysql-keynote mysql-conference axon-server zookeeper kafka keycloak
```

2. Build the Project

```bash
./mvnw clean install -DskipTests
```

3. Start Services (in order)

```bash
# Terminal 1: Discovery Server
cd discovery-server && ../mvnw spring-boot:run

# Terminal 2: Config Server (wait for Eureka)
cd config-server && ../mvnw spring-boot:run

# Terminal 3: API Gateway
cd api-gateway && ../mvnw spring-boot:run

# Terminal 4: Keynote Service
cd keynote-service && ../mvnw spring-boot:run

# Terminal 5: Conference Service
cd conference-service && ../mvnw spring-boot:run
```

## Keycloak Setup

### Accessing Keycloak Admin Console

1. Open http://localhost:8180
2. Login with: `admin` / `admin`

### Creating the Realm

1. Click on the dropdown next to "master" realm
2. Click "Create Realm"
3. Name: `conference-realm`
4. Click "Create"

### Creating a Client

1. Go to Clients → Create client
2. General Settings:

   - Client ID: `conference-app`
   - Name: `Conference Management App`
   - Click "Next"

3. Capability config:

   - Client authentication: ON
   - Authorization: OFF
   - Standard flow: ON
   - Direct access grants: ON
   - Click "Next"

4. Login settings:

   - Root URL: `http://localhost:8080`
   - Valid redirect URIs: `http://localhost:8080/*`
   - Valid post logout redirect URIs: `http://localhost:8080/*`
   - Web origins: `http://localhost:8080`
   - Click "Save"

5. Go to Credentials tab and copy the Client secret

### Creating Users

1. Go to Users → Add user
2. Fill in:

   - Username: `user1`
   - Email: `user1@example.com`
   - First name: `John`
   - Last name: `Doe`
   - Email verified: ON
   - Click "Create"

3. Go to Credentials tab:
   - Click "Set password"
   - Password: `password`
   - Temporary: OFF
   - Click "Save"

### Creating Roles

1. Go to Realm roles → Create role
2. Create roles: `admin`, `user`, `manager`
3. Assign roles to users in Users Role mappings

### Getting an Access Token (Testing)

```bash
# Get token
curl -X POST http://localhost:8180/realms/conference-realm/protocol/openid-connect/token \
  -H "Content-Type: application/x-www-form-urlencoded" \
  -d "grant_type=password" \
  -d "client_id=conference-app" \
  -d "client_secret=YOUR_CLIENT_SECRET" \
  -d "username=user1" \
  -d "password=password"

# Use token in API calls
curl -H "Authorization: Bearer YOUR_ACCESS_TOKEN" http://localhost:8080/api/keynotes
```

## API Endpoints

### Keynote Service

| Method | Endpoint                      | Description       |
| ------ | ----------------------------- | ----------------- |
| GET    | `/api/keynotes`               | Get all keynotes  |
| GET    | `/api/keynotes/{id}`          | Get keynote by ID |
| POST   | `/api/keynotes/commands`      | Create keynote    |
| PUT    | `/api/keynotes/commands/{id}` | Update keynote    |
| DELETE | `/api/keynotes/commands/{id}` | Delete keynote    |

### Conference Service

| Method | Endpoint                         | Description          |
| ------ | -------------------------------- | -------------------- |
| GET    | `/api/conferences/{id}`          | Get conference by ID |
| POST   | `/api/conferences/commands`      | Create conference    |
| PUT    | `/api/conferences/commands/{id}` | Update conference    |
| DELETE | `/api/conferences/commands/{id}` | Delete conference    |

### Review Service

| Method | Endpoint                                 | Description               |
| ------ | ---------------------------------------- | ------------------------- |
| GET    | `/api/reviews/{id}`                      | Get review by ID          |
| GET    | `/api/reviews/conference/{conferenceId}` | Get reviews by conference |
| POST   | `/api/reviews/commands`                  | Create review             |
| PUT    | `/api/reviews/commands/{id}`             | Update review             |
| DELETE | `/api/reviews/commands/{id}`             | Delete review             |

## Example API Calls

### Create a Keynote

```bash
curl -X POST http://localhost:8080/api/keynotes/commands \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Doe",
    "firstName": "John",
    "email": "john.doe@example.com",
    "function": "Software Architect"
  }'
```

### Create a Conference

```bash
curl -X POST http://localhost:8080/api/conferences/commands \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Spring Cloud Summit 2024",
    "type": "ACADEMIC",
    "date": "2024-06-15",
    "duration": 8,
    "registeredCount": 150
  }'
```

### Create a Review

```bash
curl -X POST http://localhost:8080/api/reviews/commands \
  -H "Content-Type: application/json" \
  -d '{
    "conferenceId": "YOUR_CONFERENCE_ID",
    "text": "Excellent conference with great speakers!",
    "stars": 5
  }'
```

## Configuration

### Environment Variables

| Variable                               | Default                       | Description         |
| -------------------------------------- | ----------------------------- | ------------------- |
| `SPRING_DATASOURCE_URL`                | See application.yml           | Database URL        |
| `AXON_AXONSERVER_SERVERS`              | localhost:8124                | Axon Server address |
| `SPRING_KAFKA_BOOTSTRAP_SERVERS`       | localhost:9092                | Kafka brokers       |
| `EUREKA_CLIENT_SERVICEURL_DEFAULTZONE` | http://localhost:8761/eureka/ | Eureka server       |
