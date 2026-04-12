# Project Summary

This project is a Spring Boot application for managing a nail studio. It provides a RESTful API for managing clients, services, studios, and appointments.

## Endpoints

### Client API

*   **GET /clients**: Get all clients.
    *   **Response**: A list of client objects.
*   **GET /clients/{id}**: Get a client by ID.
    *   **Parameters**:
        *   `id` (path variable): The ID of the client.
    *   **Response**: The client object.
*   **POST /clients**: Create a new client.
    *   **Request Body**:
        *   `fullName`: The full name of the client.
        *   `phoneNumber`: The phone number of the client.
        *   `email`: The email of the client.
        *   `note`: A note about the client.
    *   **Response**: The created client object.
*   **PUT /clients/{id}**: Update a client.
    *   **Parameters**:
        *   `id` (path variable): The ID of the client.
    *   **Request Body**:
        *   `fullName`: The full name of the client.
        *   `phoneNumber`: The phone number of the client.
        *   `email`: The email of the client.
        *   `note`: A note about the client.
    *   **Response**: The updated client object.
*   **DELETE /clients/{id}**: Delete a client.
    *   **Parameters**:
        *   `id` (path variable): The ID of the client.
    *   **Response**: A confirmation message.

### Studio API

*   **GET /studios**: Get all studios.
    *   **Response**: A list of studio objects.
*   **GET /studios/{id}**: Get a studio by ID.
    *   **Parameters**:
        *   `id` (path variable): The ID of the studio.
    *   **Response**: The studio object.
*   **POST /studios**: Create a new studio.
    *   **Request Body**:
        *   `address`: The address of the studio.
        *   `workingHours`: The working hours of the studio.
        *   `phoneNumber`: The phone number of the studio.
    *   **Response**: The created studio object.
*   **PUT /studios/{id}**: Update a studio.
    *   **Parameters**:
        *   `id` (path variable): The ID of the studio.
    *   **Request Body**:
        *   `address`: The address of the studio.
        *   `workingHours`: The working hours of the studio.
        *   `phoneNumber`: The phone number of the studio.
    *   **Response**: The updated studio object.
*   **DELETE /studios/{id}**: Delete a studio.
    *   **Parameters**:
        *   `id` (path variable): The ID of the studio.
    *   **Response**: A confirmation message.

### Service API

*   **GET /services**: Get all services.
    *   **Response**: A list of service objects.
*   **GET /services/{id}**: Get a service by ID.
    *   **Parameters**:
        *   `id` (path variable): The ID of the service.
    *   **Response**: The service object.
*   **POST /services**: Create a new service.
    *   **Request Body**:
        *   `name`: The name of the service.
        *   `cost`: The cost of the service.
        *   `costOfMaterials`: The cost of materials for the service.
        *   `workTime`: The time required for the service.
    *   **Response**: The created service object.
*   **PUT /services/{id}**: Update a service.
    *   **Parameters**:
        *   `id` (path variable): The ID of the service.
    *   **Request Body**:
        *   `name`: The name of the service.
        *   `cost`: The cost of the service.
        *   `costOfMaterials`: The cost of materials for the service.
        *   `workTime`: The time required for the service.
    *   **Response**: The updated service object.
*   **DELETE /services/{id}**: Delete a service.
    *   **Parameters**:
        *   `id` (path variable): The ID of the service.
    *   **Response**: A confirmation message.

### Appointment API

*   **GET /appointments**: Get all appointments.
    *   **Response**: A list of appointment objects.
*   **GET /appointments/{id}**: Get an appointment by ID.
    *   **Parameters**:
        *   `id` (path variable): The ID of the appointment.
    *   **Response**: The appointment object.
*   **POST /appointments**: Create a new appointment.
    *   **Request Body**:
        *   `client_id`: The ID of the client.
        *   `service_id`: The ID of the service.
        *   `response`: The response for the appointment.
        *   `status`: The status of the appointment.
        *   `dateTime`: The date and time of the appointment.
    *   **Response**: The created appointment object.
*   **PUT /appointments/{id}**: Update an appointment.
    *   **Parameters**:
        *   `id` (path variable): The ID of the appointment.
    *   **Request Body**:
        *   `client_id`: The ID of the client.
        *   `service_id`: The ID of the service.
        *   `response`: The response for the appointment.
        *   `status`: The status of the appointment.
        *   `dateTime`: The date and time of the appointment.
    *   **Response**: The updated appointment object.

## Business Logic

The business logic for each endpoint is straightforward. The controllers handle the HTTP requests and responses, and the repositories handle the database operations. The `Create` and `Update` requests are validated before being processed.
