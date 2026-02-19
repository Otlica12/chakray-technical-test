# CHAKRAY -- Prueba: De Jesus Otlica Carlos Alberto

REST API -- Desarrollado con Spring Boot para la gestión de usuarios.

## Tecnologias
- Java 17
- Spring Boot 3.5.10
- Spring Data JPA
- Spring Web
- Spring Validation
- MySQL
- Lombok
- OpenAPI (Swagger)
- AES256 Encryption
- JUnit 5 & Mockito
- Maven

## How to Run

## 1.- Requirements
- Java 17
- Maven
- MySQL 8+

## 2.- Create Database

Make sure MySQL is running on port 3307.

Create the database:

```sql
CREATE DATABASE chakray_users;
Configure Database
Update application.properties with your local credentials:

properties
# Configure your local database credentials

spring.datasource.url=jdbc:mysql://localhost:3307/chakray_users?useSSL=false&serverTimezone=UTC
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update

# Only for development
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
Run the Application
Using Maven:

arduino
mvn spring-boot:run
Or build and run the jar:

bash
mvn clean install
java -jar target/chakray-0.0.1-SNAPSHOT.jar
Application runs at:

arduino
http://localhost:8080
API Documentation
Swagger UI available at:

bash
http://localhost:8080/swagger-ui.html
Timezone
The application uses Madagascar timezone (Indian/Antananarivo) as required.

Run Tests
bash
mvn test