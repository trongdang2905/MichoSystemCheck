# Micho System Check

Small order management and sales reporting web app, built while learning how a Java web application works end to end: servlet, DAO, JDBC and JSP.

![Java](https://img.shields.io/badge/Java-17-orange)
![Jakarta EE](https://img.shields.io/badge/Jakarta%20EE-10-blue)
![MySQL](https://img.shields.io/badge/MySQL-8-blue)

## Features

- Place orders
- Export invoices
- Sales report
- Peak hours analysis

## Tech stack

Java 17, Jakarta Servlet, JSP, JDBC, MySQL, Apache Tomcat 10, Apache Ant (NetBeans project).

## Architecture

```
src/java
├── controller/   Servlets: PlaceOrder, ExportInvoice, SalesReport, PeakHours
├── dao/          JDBC data access
├── model/        Order, OrderItem, Product, SaleReport
└── util/         Invoice and report generators
web/              JSP views
```

## Getting started

**Requirements:** JDK 17+, Apache Tomcat 10, MySQL 8, MySQL Connector/J.

1. Create the `micho_db` database in MySQL.
2. Add MySQL Connector/J to the project libraries.
3. Set the environment variables for the Tomcat process:

   | Variable | Required | Description |
   |---|---|---|
   | `DB_PASSWORD` | yes | MySQL password |
   | `DB_USER` | no | MySQL user, default `root` |
   | `DB_URL` | no | JDBC URL, default `localhost:3306/micho_db` |

4. Open the project in NetBeans, add Tomcat as the server, then **Run**.
