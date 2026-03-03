# SE4010-microservices-lab
A Dockerized microservices system with Spring Boot and Node.js, featuring Item, Order, and Payment services connected via an API Gateway. Built to demonstrate REST API design, containerization, and service orchestration using Docker Compose.


# SE4010-microservices-lab

🚀 Microservices Lab - IT22208262

📘 Module: Current Trends in Software Engineering (SE4010) – 2026

🧩 Spring Boot + 🌐 API Gateway + 🐳 Docker

## 📖 Project Overview

This project demonstrates a Microservices Architecture built using:

☕ Spring Boot  
🌐 Spring Cloud Gateway  
🐳 Docker  
📦 Docker Compose  
🧪 Postman

💳 Node.js (for Payment Service)

The system consists of 3 independent microservices, all accessed through a single API Gateway.

---

## 🏗️ System Architecture

Client (Postman / Browser)
        │
        ▼
🌐 API Gateway (8080)
        │
┌────────┼────────┐
▼        ▼        ▼
📦 Item   🧾 Order  💳 Payment
(8081)   (8082)     (8083)

---

## 📌 Services & Ports

| Service Name       | Port | Description         |
| ------------------ | ---- | ------------------- |
| 🌐 API Gateway     | 8080 | Routes all requests |
| 📦 Item Service    | 8081 | Manages products    |
| 🧾 Order Service   | 8082 | Manages orders      |
| 💳 Payment Service | 8083 | Manages payments (Node.js) |

---

## 🔁 Gateway Routing Rules

| Request Path   | Routed To       |
| -------------- | --------------- |
| `/items/**`    | Item Service    |
| `/orders/**`   | Order Service   |
| `/payments/**` | Payment Service |

All client requests must go through: http://localhost:8080

---

## 🛠️ Technologies Used

☕ Java 17  
🌱 Spring Boot 3.x  
🌐 Spring Cloud Gateway  
📦 Maven  
🐳 Docker  
🐳 Docker Compose  
🧪 Postman  
💳 Payment Service: Node.js

---

## 📂 Project Structure

microservices-lab/
│
├── 📦 item-service/
├── 🧾 order-service/
├── 💳 payment-service/ (Node.js)
├── 🌐 api-gateway/
├── 🐳 docker-compose.yml
└── 📘 README.md

Each service contains:
    - Spring Boot Application (except Payment Service)
    - REST Controller
    - Dockerfile
    - Maven Configuration (except Payment Service)
    - Payment Service is implemented in Node.js

---

## 🐳 Running the Project

🔹 Step 1: Build All Services
    From the root folder:
        docker-compose build

🔹 Step 2: Start All Containers
    docker-compose up

🔹 Step 3: Check Running Containers
    docker ps

You should see 4 running containers: item-service, order-service, payment-service, api-gateway

---

## 🧪 API Testing (Postman)

⚠️ All requests must go through API Gateway (Port 8080)

---

## 📦 Item Service

The Item Service manages product data and exposes REST endpoints for CRUD operations. Example endpoints:

- `POST /items` - Create a new item
- `GET /items` - Retrieve all items
- `GET /items/{id}` - Retrieve item by ID
- `PUT /items/{id}` - Update item
- `DELETE /items/{id}` - Delete item

---

## 💳 Payment Service

The Payment Service is implemented using Node.js and handles payment-related operations. Example endpoints:

- `POST /payments` - Create a new payment
- `GET /payments` - Retrieve all payments
- `GET /payments/{id}` - Retrieve payment by ID

---

## Evidence

The `evidence` directory contains images that demonstrate the functionality of each microservice and their endpoints. These screenshots provide proof of the services running and their responses.

### Included Evidence Images

- `Create Item.png`: Shows the process of creating a new item via the Item Service.
- `Create Order.png`: Demonstrates creating an order through the Order Service.
- `Create Payment.png`: Illustrates making a payment using the Payment Service.
- `Get All Items.png`: Displays the retrieval of all items from the Item Service.
- `Get All Payments.png`: Shows fetching all payments from the Payment Service.
- `Get Image By Id.png`: Example of retrieving an image by its ID.
- `Get Order By Id.png`: Shows fetching a specific order by its ID.
- `Get Orders.png`: Demonstrates retrieving all orders from the Order Service.

Refer to the [`evidence`](evidence/) folder for these images and use them as visual confirmation of the system's functionality.

---

## 🖼️ Example Evidence Images

### Item Service - Get All Items

GET http://localhost:8080/items

![Get All Items Screenshot](evidence/Get%20All%20Items.png)

### Order Service - Create Order

POST http://localhost:8080/orders

![Create Order Screenshot](evidence/Create%20Order.png)

### Payment Service - Create Payment (Node.js)

POST http://localhost:8080/payments

![Create Payment Screenshot](evidence/Create%20Payment.png)

### Payment Service - Get All Payments

GET http://localhost:8080/payments

![Get All Payments Screenshot](evidence/Get%20All%20Payments.png)

### Item Service - Get Image By Id

GET http://localhost:8080/items/image/{id}

![Get Image By Id Screenshot](evidence/Get%20Image%20By%20Id.png)

### Order Service - Get Order By Id

GET http://localhost:8080/orders/{id}

![Get Order By Id Screenshot](evidence/Get%20Order%20By%20Id.png)

### Order Service - Get Orders

GET http://localhost:8080/orders

![Get Orders Screenshot](evidence/Get%20Orders.png)

