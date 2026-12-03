# 📚 Smart Library Management System

## 📌 Project Overview

The Smart Library Management System is a web-based application developed using Java Spring Boot and MySQL to simplify and manage daily library operations.

The application helps librarians manage books, members, authors, categories, book loans, reservations, and fines efficiently. It reduces manual work and maintains library records digitally.

## 🎯 Project Objectives

- Digitize library management activities.
- Manage book and member information.
- Simplify book issuing and returning.
- Provide secure user authentication.
- Maintain organized library records.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Backend programming |
| Spring Boot | Backend framework |
| Spring Data JPA | Database operations |
| Spring Security | Authentication and security |
| MySQL | Database management |
| HTML | Web page structure |
| CSS | Web page styling |
| Thymeleaf | Dynamic web pages |
| Maven | Project dependency management |
| Eclipse IDE | Development environment |

## 📂 Project Modules

### 1. User Management
- User login and authentication.
- User account management.
- Role-based access.

### 2. Book Management
- Add new books.
- View book details.
- Update book information.
- Delete book records.

### 3. Author Management
- Maintain author information.
- Manage author records.

### 4. Category Management
- Organize books by category.
- Maintain category information.

### 5. Member Management
- Add and manage library members.
- Maintain member details.

### 6. Loan Management
- Manage book issue records.
- Track due dates and returns.

### 7. Reservation Management
- Maintain book reservation records.

### 8. Fine Management
- Maintain library fine records.

## 🏗️ Application Architecture

The application follows a layered architecture:

1. Controller Layer – Handles incoming requests.
2. Service Layer – Implements business logic.
3. Repository Layer – Communicates with the database.
4. Entity Layer – Represents database tables.
5. Database Layer – Stores application information using MySQL.

## 🔐 Security Features

- Spring Security-based authentication.
- BCrypt password encryption.
- Login and logout functionality.
- Role-based authorization.

## 🗄️ Database

Database: MySQL

Database name: `smart_library_db1`

Main entities:

- User
- Book
- Author
- Category
- Member
- Loan
- Reservation
- Fine

## ⚙️ Installation and Setup

### Prerequisites

- Java JDK 21
- Eclipse IDE
- MySQL Server
- MySQL Workbench
- Maven

### Step 1: Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/smart-library-management-system.git
```

### Step 2: Import into Eclipse

1. Open Eclipse IDE.
2. Select File → Import.
3. Select Maven → Existing Maven Projects.
4. Browse to the cloned project folder.
5. Click Finish.

### Step 3: Create MySQL Database

Open MySQL Workbench and execute:

```sql
CREATE DATABASE smart_library_db1;
```

### Step 4: Configure Database

Open `src/main/resources/application.properties`.

Update your own MySQL credentials:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/smart_library_db1
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
```

Replace `YOUR_PASSWORD` with your local MySQL password.

### Step 5: Run the Application

1. Right-click the main Spring Boot application class.
2. Select Run As → Spring Boot App.
3. Wait until the application starts successfully.

### Step 6: Open the Application

Open your browser:

```text
http://localhost:8081/login
```

## 🚀 Future Enhancements

- Email notifications.
- Online book renewal.
- Advanced search and filtering.
- Library activity reports.
- Improved dashboard and analytics.

## 👩‍💻 Author

Soumya Edharapu
Sanket Misal
DHANSHREE RAVSAHEB PANMAND

Java Full Stack Developer
