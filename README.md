# Supplier Order Management - Spring Boot Application
## FSAD Lab Exam | Package: com.klef.fsad.exam | DB: fsadexam

---

## Project Structure

```
supplierorder/
├── pom.xml
└── src/
    └── main/
        ├── java/com/klef/fsad/exam/
        │   ├── SupplierOrderApplication.java       ← Main class
        │   ├── model/
        │   │   └── SupplierOrder.java              ← Entity
        │   ├── repository/
        │   │   └── SupplierOrderRepository.java    ← JPA Repository
        │   ├── service/
        │   │   ├── SupplierOrderService.java        ← Interface
        │   │   └── SupplierOrderServiceImpl.java   ← Implementation
        │   └── controller/
        │       └── SupplierOrderController.java    ← REST Controller
        └── resources/
            └── application.properties              ← DB Config
```

---

## SupplierOrder Entity Fields

| Field            | Type      | Description                      |
|-----------------|-----------|----------------------------------|
| supplierOrderId | int       | Manual ID (NOT auto-generated)   |
| name            | String    | Order name                       |
| orderDate       | LocalDate | Date of order (YYYY-MM-DD)       |
| status          | String    | e.g., PENDING, APPROVED, SHIPPED |
| supplierName    | String    | Name of supplier                 |
| quantity        | int       | Quantity ordered                 |
| unitPrice       | double    | Price per unit                   |
| totalAmount     | double    | Total order amount               |
| deliveryAddress | String    | Delivery location                |

---

## Setup Instructions

### Step 1: Create MySQL Database
```sql
CREATE DATABASE fsadexam;
```

### Step 2: Update application.properties
Edit `src/main/resources/application.properties`:
```
spring.datasource.username=root        ← change if needed
spring.datasource.password=root        ← change to your MySQL password
```

### Step 3: Run the Application
```bash
mvn spring-boot:run
```
OR right-click `SupplierOrderApplication.java` → Run As → Spring Boot App

---

## Postman API Testing

### Operation 1 – POST: Add SupplierOrder

- **Method:** `POST`
- **URL:** `http://localhost:8080/api/supplierorder/add`
- **Headers:** `Content-Type: application/json`
- **Body (raw → JSON):**

```json
{
    "supplierOrderId": 101,
    "name": "Office Supplies Order",
    "orderDate": "2024-12-01",
    "status": "PENDING",
    "supplierName": "ABC Traders",
    "quantity": 50,
    "unitPrice": 25.50,
    "totalAmount": 1275.00,
    "deliveryAddress": "KLEF University, Vaddeswaram, AP"
}
```

**Expected Response (201 Created):**
```
Supplier Order Added Successfully with ID: 101
```

---

### Operation 2 – GET: View All SupplierOrders

- **Method:** `GET`
- **URL:** `http://localhost:8080/api/supplierorder/all`
- **Headers:** None required

**Expected Response (200 OK):**
```json
[
    {
        "supplierOrderId": 101,
        "name": "Office Supplies Order",
        "orderDate": "2024-12-01",
        "status": "PENDING",
        "supplierName": "ABC Traders",
        "quantity": 50,
        "unitPrice": 25.50,
        "totalAmount": 1275.00,
        "deliveryAddress": "KLEF University, Vaddeswaram, AP"
    }
]
```

---

## Key Notes
- `supplierOrderId` **MUST** be provided manually — it is NOT auto-generated
- Sending `supplierOrderId: 0` or duplicate IDs will return a `400 Bad Request`
- Table name in MySQL: `supplier_orders`
- JPA auto-creates the table on first run (`ddl-auto=update`)
