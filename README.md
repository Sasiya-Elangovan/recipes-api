# Recipe Data Collection and API Development

##  Description
This is a Spring Boot REST API application that:

- Parses recipe data from a JSON file
- Stores data in MySQL database
- Provides REST APIs:
    - POST /recipes
    - GET /recipes/top

---

## Technologies Used
- Java 21
- Spring Boot 3.5.11
- Spring Data JPA
- MySQL
- Maven

---

##  Setup Instructions

### 1️. Create Database
Run in MySQL:

CREATE DATABASE recipe_db;

### 2️. Update application.properties

spring.datasource.url=jdbc:mysql://localhost:3306/recipe_db
spring.datasource.username=root
spring.datasource.password=your_password

### 3. Run Application
Run RecipesApplication.java

Application runs at:
http://localhost:8080

---

## API Endpoints

### POST /recipes
Creates a new recipe.

### GET /recipes/top?limit=2
Returns top-rated recipes.

---

## 📸 Screenshots

### POST /recipes

![POST API](screenshots/post_api.png)

---

### GET /recipes/top

![GET API](screenshots/get_api.png)

![GET API](screenshots/get_api_limit.png)

![GET API](screenshots/limit.png)

---

### Database Table

![Database](screenshots/database.png)