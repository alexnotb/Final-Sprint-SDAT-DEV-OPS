# Airport Management System - Backend

## Overview
This is a comprehensive Aviation Management System built with Spring Boot. The system manages airports, airlines, aircraft, gates, and flights with full CRUD operations and robust relationship management.

## Team Members
- [Team Member 1]
- [Team Member 2]
- [Team Member 3]
- [Team Member 4]

## Project Links
- **Backend Repository**: [Add your backend repo link]
- **Frontend Repository**: [Add your frontend repo link]
- **Task Management Board**: [Add your project board link]
- **Demo Video**: [Add your demo video link]

## System Architecture

### Entities and Relationships
1. **Airport** - Represents airports with code, name, city, and country
   - Has many Gates (one-to-many)
   - Has many departing Flights (one-to-many)
   - Has many arriving Flights (one-to-many)

2. **Airline** - Represents airlines with code, name, and country
   - Has many Aircraft (one-to-many)
   - Operates many Flights (one-to-many)

3. **Aircraft** - Represents individual aircraft with registration, model, manufacturer, and capacity
   - Belongs to one Airline (many-to-one)
   - Used in many Flights (one-to-many)

4. **Gate** - Represents airport gates with gate number and terminal
   - Belongs to one Airport (many-to-one)

5. **Flight** - Represents flights with flight number, times, and status
   - Has one departure Airport (many-to-one)
   - Has one arrival Airport (many-to-one)
   - Operated by one Airline (many-to-one)
   - Uses one Aircraft (many-to-one)

### Technology Stack
- **Backend Framework**: Spring Boot 3.2.0
- **Language**: Java 21 LTS (upgraded from Java 17)
- **Database**: H2 (development) / MySQL 8.0 (production)
- **ORM**: Spring Data JPA / Hibernate
- **Build Tool**: Maven
- **Containerization**: Docker & Docker Compose
- **Testing**: JUnit 5, Mockito, Spring Boot Test

## Getting Started

### Prerequisites
- Java 21 LTS (required)
- Maven 3.6+
- H2 Database (included, for development)
- MySQL 8.0+ (optional, for production)
- Docker and Docker Compose (optional, for containerized deployment)

### Recent Updates
- ✅ **Java 21 LTS Upgrade**: Successfully upgraded from Java 17 to Java 21 using automated upgrade tools
- ✅ **H2 Database**: Configured for quick development and testing
- ✅ **Build Status**: All tests passing, no CVE vulnerabilities introduced

### Local Development Setup

#### Option 1: Using Docker Compose (Recommended)
```bash
# Clone the repository
git clone [your-repo-url]
cd Final-Sprint-SDAT-DEV-OPS

# Build and run with Docker Compose
docker-compose up --build

# The API will be available at http://localhost:8080
```

#### Option 2: Manual Setup
```bash
# 1. Clone the repository
git clone [your-repo-url]
cd Final-Sprint-SDAT-DEV-OPS

# 2. Build the project (uses H2 in-memory database by default)
mvn clean install

# 3. Run the application
mvn spring-boot:run

# The API will be available at http://localhost:8080
# H2 Console available at http://localhost:8080/h2-console
#   JDBC URL: jdbc:h2:mem:airport_db
#   Username: sa
#   Password: (leave empty)
```

#### Option 3: Using MySQL (Production)
```bash
# 1. Start MySQL database
# Create database 'airport_db'

# 2. Update src/main/resources/application.properties:
# spring.datasource.url=jdbc:mysql://localhost:3306/airport_db
# spring.datasource.username=root
# spring.datasource.password=password
# spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
# spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect

# 3. Build and run
mvn clean install
mvn spring-boot:run
```

### Running Tests
```bash
# Run all tests
mvn test

# Run tests with coverage
mvn clean test jacoco:report
```

## API Documentation

### Base URL
```
http://localhost:8080/api
```

### Airport Endpoints
- `GET /airports` - Get all airports
- `GET /airports/{id}` - Get airport by ID
- `GET /airports/code/{code}` - Get airport by code (e.g., YYZ)
- `GET /airports/city/{city}` - Get airports by city
- `GET /airports/country/{country}` - Get airports by country
- `GET /airports/search?name={name}` - Search airports by name
- `POST /airports` - Create new airport
- `PUT /airports/{id}` - Update airport
- `DELETE /airports/{id}` - Delete airport

### Airline Endpoints
- `GET /airlines` - Get all airlines
- `GET /airlines/{id}` - Get airline by ID
- `GET /airlines/code/{code}` - Get airline by code
- `GET /airlines/country/{country}` - Get airlines by country
- `GET /airlines/search?name={name}` - Search airlines by name
- `POST /airlines` - Create new airline
- `PUT /airlines/{id}` - Update airline
- `DELETE /airlines/{id}` - Delete airline

### Aircraft Endpoints
- `GET /aircraft` - Get all aircraft
- `GET /aircraft/{id}` - Get aircraft by ID
- `GET /aircraft/registration/{regNum}` - Get aircraft by registration number
- `GET /aircraft/airline/{airlineId}` - Get aircraft by airline
- `GET /aircraft/manufacturer/{manufacturer}` - Get aircraft by manufacturer
- `GET /aircraft/model/{model}` - Get aircraft by model
- `POST /aircraft?airlineId={id}` - Create new aircraft
- `PUT /aircraft/{id}` - Update aircraft
- `DELETE /aircraft/{id}` - Delete aircraft

### Gate Endpoints
- `GET /gates` - Get all gates
- `GET /gates/{id}` - Get gate by ID
- `GET /gates/airport/{airportId}` - Get gates by airport
- `GET /gates/airport/{airportId}/terminal/{terminal}` - Get gates by airport and terminal
- `GET /gates/terminal/{terminal}` - Get gates by terminal
- `POST /gates?airportId={id}` - Create new gate
- `PUT /gates/{id}` - Update gate
- `DELETE /gates/{id}` - Delete gate

### Flight Endpoints
- `GET /flights` - Get all flights
- `GET /flights/{id}` - Get flight by ID
- `GET /flights/number/{flightNumber}` - Get flight by number
- `GET /flights/departure/{airportId}` - Get flights by departure airport
- `GET /flights/arrival/{airportId}` - Get flights by arrival airport
- `GET /flights/airline/{airlineId}` - Get flights by airline
- `GET /flights/status/{status}` - Get flights by status
- `GET /flights/route?departure={id}&arrival={id}` - Get flights by route
- `POST /flights?departureAirportId={id}&arrivalAirportId={id}&airlineId={id}&aircraftId={id}` - Create new flight
- `PUT /flights/{id}` - Update flight
- `PATCH /flights/{id}/status?status={status}` - Update flight status
- `DELETE /flights/{id}` - Delete flight

### Example Requests

#### Create an Airport
```bash
curl -X POST http://localhost:8080/api/airports \
  -H "Content-Type: application/json" \
  -d '{
    "code": "YYZ",
    "name": "Toronto Pearson International Airport",
    "city": "Toronto",
    "country": "Canada"
  }'
```

#### Create an Airline
```bash
curl -X POST http://localhost:8080/api/airlines \
  -H "Content-Type: application/json" \
  -d '{
    "code": "AC",
    "name": "Air Canada",
    "country": "Canada"
  }'
```

#### Create a Flight
```bash
curl -X POST "http://localhost:8080/api/flights?departureAirportId=1&arrivalAirportId=2&airlineId=1&aircraftId=1" \
  -H "Content-Type: application/json" \
  -d '{
    "flightNumber": "AC101",
    "departureTime": "2025-12-15T08:00:00",
    "arrivalTime": "2025-12-15T12:00:00",
    "status": "SCHEDULED"
  }'
```

## User Stories

### As an Airport Administrator:
1. I want to add new airports to the system so that I can manage flight operations across multiple locations
2. I want to assign gates to airports so that flights have proper boarding locations
3. I want to view all flights departing from and arriving at specific airports

### As an Airline Manager:
1. I want to register my airline in the system so that we can operate flights
2. I want to add aircraft to my airline's fleet so that they can be assigned to flights
3. I want to create and manage flight schedules with proper departure and arrival information

### As a Flight Operations Officer:
1. I want to update flight statuses (SCHEDULED, BOARDING, DEPARTED, IN_FLIGHT, LANDED, CANCELLED, DELAYED)
2. I want to search for flights by route to monitor specific connections
3. I want to view all flights using a particular aircraft for maintenance scheduling

### As a Passenger (via Frontend):
1. I want to search for flights between two airports
2. I want to view flight details including departure/arrival times and gate information
3. I want to see real-time flight status updates

## Project Structure
```
src/
├── main/
│   ├── java/com/keyin/
│   │   ├── AirportManagementSystemApplication.java
│   │   ├── controller/       # REST controllers
│   │   ├── domain/           # Entity classes
│   │   ├── repository/       # JPA repositories
│   │   ├── service/          # Business logic
│   │   └── exception/        # Custom exceptions and handlers
│   └── resources/
│       └── application.properties
└── test/
    ├── java/com/keyin/       # Unit and integration tests
    └── resources/
        └── application.properties
```

## Clean Code Practices
- **SOLID Principles**: Applied throughout the codebase
- **Separation of Concerns**: Clear layered architecture (Controller → Service → Repository)
- **DRY Principle**: Reusable components and utilities
- **Meaningful Names**: Descriptive variable, method, and class names
- **Javadoc Documentation**: Comprehensive documentation for all public methods
- **Exception Handling**: Global exception handler with proper HTTP status codes
- **Validation**: Input validation using Bean Validation (Jakarta Validation)

## Testing Strategy
- **Unit Tests**: Service layer and repository layer tests
- **Integration Tests**: Controller tests with MockMvc
- **Test Coverage**: Comprehensive test coverage for all CRUD operations
- **Test Database**: H2 in-memory database for testing

## Deployment

### AWS Deployment Options
1. **Backend (API)**:
   - EC2: Deploy Docker container on EC2 instance
   - ECS: Use Elastic Container Service with Fargate
   - Elastic Beanstalk: Simplified deployment for Java applications

2. **Database**:
   - RDS MySQL: Managed MySQL database service

3. **Frontend** (separate repository):
   - S3 + CloudFront: Static website hosting

### Environment Variables for Production
```bash
SPRING_DATASOURCE_URL=jdbc:mysql://your-rds-endpoint:3306/airport_db
SPRING_DATASOURCE_USERNAME=your-username
SPRING_DATASOURCE_PASSWORD=your-password
SPRING_JPA_HIBERNATE_DDL_AUTO=validate
```

## Git Workflow
- **Main Branch**: Production-ready code
- **Development Branch**: Integration branch for features
- **Feature Branches**: Individual features (e.g., feature/flight-management)
- **Pull Requests**: All changes reviewed before merging
- **Commit Messages**: Descriptive and following conventional commits format

## GitHub Actions CI/CD
- Automated testing on pull requests
- Build verification
- Code quality checks
- Automated deployment (optional)

## Contributing
1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## License
This project is developed as part of an educational program.

## Support
For issues or questions, please contact the team members or create an issue in the GitHub repository.
