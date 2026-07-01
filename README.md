# Server-Client Model for Application - Product Management System

## Project Overview
A Spring Boot RESTful API for Product Management System that demonstrates the Client-Server architecture and data flow model.

## API Endpoints

### Get All Products
- **Endpoint:** `GET /api/v1/products`
- **Description:** Retrieve all products from the system
- **Response:** JSON array of products

### Get Product by ID
- **Endpoint:** `GET /api/v1/products/{id}`
- **Description:** Retrieve a specific product by ID
- **Response:** JSON object of a single product

### Create Product
- **Endpoint:** `POST /api/v1/products`
- **Description:** Create a new product
- **Request Body:** JSON object with product details
- **Response:** JSON object of created product

### Update Product
- **Endpoint:** `PUT /api/v1/products/{id}`
- **Description:** Update an existing product
- **Request Body:** JSON object with updated product details
- **Response:** JSON object of updated product

### Delete Product
- **Endpoint:** `DELETE /api/v1/products/{id}`
- **Description:** Delete a product by ID
- **Response:** 204 No Content or success message

## Architecture
- **Controller:** Handles HTTP requests and responses
- **Service:** Business logic layer
- **Repository:** Data access layer (in-memory for this demo)
- **Model/Entity:** Product entity

## Data Storage
Products are stored in-memory using ArrayList for demonstration purposes.
