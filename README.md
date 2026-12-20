# Furniture Showroom Management System

A Java Swing desktop application with a PostgreSQL database for managing a furniture showroom:
purchasing from suppliers, stock in several warehouses, customer orders, installments, deliveries,
employees and printable reports. Built as a university database course project.

## Features

| Role | What it can do |
| --- | --- |
| **Manager** | Add, search, edit and delete employees (5 types); manage the furniture catalog and warehouses |
| **Supplyment Accountant** | Manage suppliers and supplyments (purchases); view inventory and update selling prices; Inventory and Purchases reports |
| **Customer Accountant** | Create and update orders; installment plans and payments; deliveries; print order invoices |

Highlights:

- Inventory rows are created automatically by a database trigger when a supplyment is saved.
- Current quantity is calculated (supplied minus ordered), never stored.
- Installment plans are created automatically for Installment orders.
- Employee age and monthly salary are calculated from stored data.
- Reports are built with JasperReports.

## Technologies

- Java 26 (Swing, FlatLaf 3.5.4, JCalendar)
- PostgreSQL and JDBC
- JasperReports
- Apache Maven, developed in Apache NetBeans

## Getting started

1. **Create the database**

   Connect to PostgreSQL as an administrator and execute:

   ```sql
   CREATE USER showroom_user WITH PASSWORD '1234';

2. **Load the schema and sample data**

   Run `sql/schema.sql` on the newly created `showroom` database using pgAdmin Query Tool or:

   ```bash
   psql -U showroom_user -d showroom -f sql/schema.sql
   ```

   **Note:** The SQL file is intended to be executed once on a new, empty database. Do not run it again on an existing database without resetting the database first.

3. **Check the connection settings** in `JDBConnection.java` (host, port, database, user, password).

4. **Open the project in NetBeans** (or any Maven IDE), let Maven download the dependencies, then run `FurnitureShowroom`.

## Test accounts

All passwords are `1234` (plain text, for the course project only).

| Username | Role |
| --- | --- |
| `manager` | Manager |
| `purchasing` | Supplyment Accountant |
| `sales` | Customer Accountant |

## Project structure

```
src/main/java/com/mycompany/furnitureshowroom/
├── classes/      data classes with validation (Supplier, Furniture, Employee and its types, ...)
├── db_access/    database access (DAO) classes
├── gui/          Swing panels, dashboards, login and AppFrame
└── jdbc/         database connection
src/main/resources/reports/   JasperReports templates (.jrxml)
sql/schema.sql                tables, trigger and sample data
```

## Documentation

Requirements and business rules: see the project's Requirements and Business Rules document.

## Authors

- Mona Abu Mazen
- Dania Farhat
