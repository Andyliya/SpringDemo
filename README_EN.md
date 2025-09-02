<div align="center">
  <img src="./src/main/resources/static/images/logo.png" alt="logo" width="140" height="auto" />
  <h1>SpringDemo Project Introduction</h1>
  <p>A basic example project based on Spring Boot, integrating various commonly used middleware and tools, providing a complete development framework and practical cases.</p>
</div>

## Project Overview

`SpringDemo` is a basic example project based on `Spring Boot` that not only provides a basic SpringBoot framework but
also integrates various commonly used middleware and tools. It aims to provide a Spring Boot development practice case
with a complete framework, quick configuration, and easy accessibility, simplifying operations in project initialization
scenarios.

[Chinese](README.md)||[English](README_EN.md)

## Project Screenshot

<div align="center">
  <img src="./src/main/resources/static/images/logo.png" alt="Project Screenshot" width="800" height="auto" />
</div>

## Project Introduction

1. Due to the tedious process of creating `SpringBoot` projects from empty templates, requiring step-by-step
   configuration of structures and components, this basic framework project was created to simplify personal operations
   during project initialization. You can directly pull it whenever needed.
2. The project uses the technology stack that the author has worked with, covering technologies that may be involved in
   small to medium-sized projects, with most using relatively new versions.
3. To ensure universality, mutually compatible component versions were used, and compatibility issues that arose have
   been fixed.
4. This project is not just a technical demonstration but also an extensible development platform, suitable as a
   foundation for learning and practical development.

## Value and Significance

### 1. Technology Integration Demonstration

- Demonstrates integration solutions for Spring Boot with various middleware
- Covers multiple fields including data storage, message queues, and file storage
- Provides standard configurations, usage examples, and testing methods for common components
- Can be used for framework research and demonstration

### 2. Development Practice Reference

- Can serve as a development template for actual projects
- Provides complete layered architecture examples (controller-service-dao)
- Includes various design patterns and best practices
- Suitable for learning and researching Spring Boot development practices

### 3. Technical Learning Value

#### Middleware Learning

- Provides configuration and usage examples for various middleware
- Includes complete test cases
- Suitable for learning and researching various middleware

#### Architecture Design Reference

- Standard layered architecture
- Clear module division
- Good code organization structure

#### Best Practice Examples

- Configuration file management
- Log configuration
- Exception handling
- Data access
- Other components

### 4. Practical Application Value

- Project template
- Technology validation
- Training and teaching

### 5. Extension Potential

- Microservices architecture
- Cloud-native applications
- Enterprise-level applications

## Involved Scenarios

### 1. Data Storage and Management

- MySQL: Traditional relational data storage
- Redis: Caching and session management
- Neo4j: Graph data storage and relationship queries
- Elasticsearch: Full-text search and data analysis

### 2. Message Communication

- Kafka: High-throughput message processing
- RabbitMQ: Reliable message queue
- Pulsar: Distributed messaging system

### 3. File Services

- MinIO: Object storage service
- Supports file upload, download, management and other functions

### 4. Other Components

- MyBatis-Plus: Enhanced MyBatis framework
- Lombok: Simplifies Java code
- Logback: Logging framework
- FastJSON: JSON processing tool

### 5. Configuration Management

- Nacos: Configuration center and service discovery
- Lists commonly used key configurations with explanatory comments
- Supports multi-environment configuration management

## Project Structure

```
SpringDemo/
├── .mvn/                    # Maven wrapper files
├── src/
│   ├── main/
│   │   ├── java/            # Java source code
│   │       ├── SpringDemoApplication.java   # Startup class
│   │   │   └── com/andy/springdemo/
│   │   │       ├── config/     # Configuration classes
│   │   │       ├── controller/ # Controllers
│   │   │       ├── dao/        # Data access layer
│   │   │       ├── entity/     # Entity classes
│   │   │       ├── mapper/     # MyBatis mappers
│   │   │       ├── service/    # Service layer
│   │   │       └── utils/      # Utility classes
│   │   └── resources/          # Resource files
│   │       ├── application*.yml   # Configuration files
│   │       ├── banner.txt         # Startup page prompt
│   │       ├── logback.xml        # Log configuration
│   │       ├── DB/                # Database scripts
│   │       ├── static/            # Static resources
│   │       ├── assembly/          # Plugin packaging configuration
│   │       ├── bin/               # Pre-set scripts, including packaging and startup
│   │       ├── mapper/            # Mapping XML files
│   │       ├── note/              # Notes to help with learning, can be deleted
│   │       └── templates/         # Template files
│   └── test/               # Test code
└── pom.xml                # Maven configuration file
```

## Quick Start

### 1. Environment Requirements

- JDK 17+
- Maven 3.8+
- MySQL 8.0+
- Redis 6.0+
- Other middleware as needed

### 2. Configuration Instructions

- Default configuration (application.yml)
- Development environment configuration (application-dev.yml)
- Test environment configuration (application-test.yml)
- Production environment configuration (application-prod.yml)
- Configure accordingly in the appropriate environment

### 3. Start the Project

#### Backend

1. Clone the project to your local machine
2. Modify relevant parameters in the configuration files
3. Execute database initialization scripts (located in `src/main/resources/DB/` directory)
4. Run the main method of `SpringDemoApplication.java`

#### Frontend

1. Click HTML to open the static page (located in `src/main/resources/static/demo.html`)
2. Only for display purposes, meaningless, can be adjusted according to needs

#### Testing

1. The project provides multiple test classes for connectivity testing, located in `src/test/java/com/andy/springdemo/`
   directory
2. After configuring yml, click run test method, it will return connectivity提示
3. Recommended for use during development phase, please delete when actually put into use

## Notes

1. The repository provides many components, delete unnecessary components (pom.xml), configurations (yml) and code as
   needed
2. Configuration files in the repository have been configured with default meaningless values, please modify according
   to actual needs
3. The code in the repository has been tested, but it is not guaranteed to work in all environments, if you find
   problems with the code, please fix them yourself
4. This repository follows the [MulanPSL v2](LICENSE) open source license, but the technologies and component packages
   involved in the project please comply with the original authors' requirements
5. The project is for learning purposes only, please do not use for illegal purposes, the author assumes no
   responsibility
6. Please do not retain and abuse the original project developer information

## Donation

If you think this project is good, please give it a star~ You can also buy the author a coffee ^_^