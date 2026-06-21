# Food Delivery Backend

A RESTful Food Delivery Backend application built using Spring Boot, Spring Data JPA, Hibernate, and PostgreSQL. The system manages restaurants, menu items, customers, orders, and order tracking.

---

## Features

### Restaurant Management
- Add Restaurant
- View All Restaurants

### Menu Management
- Add Menu Items
- View Menu Items

### Customer Management
- Add Customer
- View Customers

### Order Management
- Place Food Orders
- View All Orders
- View Order By ID

### Order Tracking
- Track Order Status
- Update Order Status

---

## Tech Stack

### Backend
- Java 17
- Spring Boot 3
- Spring Data JPA
- Hibernate

### Database
- PostgreSQL

### Utilities
- Lombok
- Validation

### Build Tool
- Maven

---

## Project Structure

```text
src/main/java/com/fooddelivery
│
├── controller
│   ├── RestaurantController
│   ├── MenuController
│   ├── CustomerController
│   └── OrderController
│
├── dto
│   ├── RestaurantRequest
│   ├── MenuItemRequest
│   ├── CustomerRequest
│   ├── OrderRequest
│   ├── OrderItemRequest
│   └── StatusUpdateRequest
│
├── entity
│   ├── Restaurant
│   ├── MenuItem
│   ├── Customer
│   ├── FoodOrder
│   ├── OrderItem
│   └── OrderStatus
│
├── repository
│   ├── RestaurantRepository
│   ├── MenuItemRepository
│   ├── CustomerRepository
│   ├── FoodOrderRepository
│   └── OrderItemRepository
│
├── service
│   ├── RestaurantService
│   ├── MenuItemService
│   ├── CustomerService
│   └── OrderService
│
└── FoodDeliveryBackendApplication
```

---

## Database Design

### restaurants

| Column |
|----------|
| id |
| name |
| address |

---

### menu_items

| Column |
|----------|
| id |
| name |
| price |
| restaurant_id |

---

### customers

| Column |
|----------|
| id |
| name |
| phone |

---

### orders

| Column |
|----------|
| id |
| total_amount |
| created_at |
| status |
| customer_id |

---

### order_items

| Column |
|----------|
| id |
| quantity |
| subtotal |
| order_id |
| menu_item_id |

---

## Entity Relationships

```text
Restaurant
    │
    └── MenuItem

Customer
    │
    └── FoodOrder
             │
             └── OrderItem
                      │
                      └── MenuItem
```

---

## Order Status

```java
PLACED
CONFIRMED
PREPARING
OUT_FOR_DELIVERY
DELIVERED
CANCELLED
```

---

## API Endpoints

### Restaurant APIs

#### Create Restaurant

```http
POST /api/restaurants
```

Request

```json
{
  "name":"Dominos",
  "address":"Pune"
}
```

---

#### Get All Restaurants

```http
GET /api/restaurants
```

---

### Menu APIs

#### Create Menu Item

```http
POST /api/menu
```

Request

```json
{
  "name":"Margherita Pizza",
  "price":299,
  "restaurantId":1
}
```

---

#### Get All Menu Items

```http
GET /api/menu
```

---

### Customer APIs

#### Create Customer

```http
POST /api/customers
```

Request

```json
{
  "name":"Aman",
  "phone":"9876543210"
}
```

---

#### Get All Customers

```http
GET /api/customers
```

---

### Order APIs

#### Place Order

```http
POST /api/orders
```

Request

```json
{
  "customerId":1,
  "items":[
    {
      "menuItemId":1,
      "quantity":2
    }
  ]
}
```

Response

```json
{
  "id":1,
  "totalAmount":598.00,
  "status":"PLACED"
}
```

---

#### Get All Orders

```http
GET /api/orders
```

---

#### Get Order By ID

```http
GET /api/orders/{id}
```

Example

```http
GET /api/orders/1
```

---

### Order Tracking

#### Update Status

```http
PUT /api/orders/{id}/status
```

Request

```json
{
  "status":"PREPARING"
}
```

Possible Values

```text
PLACED
CONFIRMED
PREPARING
OUT_FOR_DELIVERY
DELIVERED
CANCELLED
```

---

#### Track Order

```http
GET /api/orders/{id}
```

Example Response

```json
{
  "id":1,
  "totalAmount":598.00,
  "status":"PREPARING"
}
```

---

## PostgreSQL Configuration

Create Database

```sql
CREATE DATABASE food_delivery;
```

application.properties

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/food_delivery
spring.datasource.username=postgres
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

server.port=8080
```

---

## Running The Project

### Build

Windows

```powershell
.\mvnw.cmd clean install
```

Linux / Mac

```bash
./mvnw clean install
```

---

### Run

Windows

```powershell
.\mvnw.cmd spring-boot:run
```

Linux / Mac

```bash
./mvnw spring-boot:run
```

---

## Sample PostgreSQL Data

### Restaurants

```sql
INSERT INTO restaurants(name,address)
VALUES
('Dominos','Pune'),
('KFC','Mumbai');
```

### Menu Items

```sql
INSERT INTO menu_items(name,price,restaurant_id)
VALUES
('Margherita Pizza',299,1),
('Veg Burger',149,1),
('Chicken Bucket',499,2);
```

### Customers

```sql
INSERT INTO customers(name,phone)
VALUES
('Aman','9876543210');
```

---

## Screenshots

Suggested screenshots for GitHub:

```text
01-create-restaurant.png
02-get-restaurants.png

03-create-menu-item.png
04-get-menu-items.png

05-create-customer.png
06-get-customers.png

07-place-order.png
08-get-order.png

09-update-order-status.png
10-track-order.png

11-restaurants-table.png
12-menu-items-table.png
13-customers-table.png
14-orders-table.png
15-order-items-table.png
```

---

## Skills Demonstrated

- Spring Boot REST APIs
- PostgreSQL
- Spring Data JPA
- Hibernate ORM
- Entity Relationships
- One-To-Many Mapping
- Many-To-One Mapping
- DTO Pattern
- Service Layer Architecture
- Repository Pattern
- Business Logic Implementation
- Order Processing
- Order Tracking System
- Maven

---

## What I Learned

- Complex Entity Design
- JPA Relationships
- Bidirectional Mapping
- Order Management Systems
- Restaurant & Menu Modeling
- Customer Management
- Status Tracking Workflow
- Spring Boot Project Architecture
- PostgreSQL Integration

---

## Author

**Aman**

Java Backend Developer

Spring Boot | PostgreSQL | Hibernate | REST APIs