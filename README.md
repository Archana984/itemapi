Item Management REST API

This is a simple Spring Boot application that provides REST APIs for managing items.

Features:
- Add a new item
- Get item by ID
- In-memory storage using ArrayList
- Input validation

API Endpoints:

POST /items
Adds a new item.

GET /items/{id}
Fetches an item by its ID.

How to Run:
1. Import the project into Eclipse as a Maven project.
2. Run ItemapiApplication.java as a Spring Boot application.
3. Use Postman to test the APIs.

Example JSON for POST:
{
  "id": 1,
  "name": "Laptop",
  "description": "HP Laptop",
  "price": 45000
}
