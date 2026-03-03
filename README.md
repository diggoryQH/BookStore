# 📚 BookStore – Online Book Trading Platform

A full-featured web application for searching, buying, and selling books, built with **Spring Boot 3** and following the **MVC architecture**.

---

## 🖥️ Demo

> 🔗 GitHub: [https://github.com/diggoryQH/BookStore](https://github.com/diggoryQH/BookStore)

---

## ✨ Features

- 🔍 **Advanced Search & Filtering** – Search books by title, author, category, and price range
- 🛒 **Buy & Sell Books** – Users can list books for sale and purchase from others
- 🔐 **Authentication & Authorization** – Secure login/register with role-based access (User / Admin)
- 📦 **Full CRUD** – Create, read, update, delete books and user management
- ⚡ **AJAX Integration** – Smooth UX with dynamic page updates (no full reloads)
- 👤 **Session Management** – Persistent login sessions with Spring Session

---

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| Backend | Spring Boot 3, Spring MVC, Spring Data JPA, Hibernate |
| Security | Spring Security, Spring Session |
| Frontend | JSP, Bootstrap 5, jQuery, AJAX |
| Database | MySQL |
| Build Tool | Maven |
| Version Control | Git |

---

## 📁 Project Structure

```
BookStore/
├── src/
│   ├── main/
│   │   ├── java/com/bookstore/
│   │   │   ├── controller/      # MVC Controllers
│   │   │   ├── service/         # Business Logic Layer
│   │   │   ├── repository/      # Data Access Layer (Spring Data JPA)
│   │   │   ├── model/           # JPA Entities
│   │   │   ├── dto/             # Data Transfer Objects
│   │   │   └── config/          # Spring Security & App Config
│   │   ├── resources/
│   │   │   ├── application.properties
│   │   │   └── static/          # CSS, JS, Images
│   │   └── webapp/
│   │       └── WEB-INF/views/   # JSP Templates
│   └── test/
├── pom.xml
└── README.md
```

---

## ⚙️ Getting Started

### Prerequisites

- Java 17+
- Maven 3.8+
- MySQL 8.0+

### Installation

**1. Clone the repository**
```bash
git clone https://github.com/diggoryQH/BookStore.git
cd BookStore
```

**2. Configure the database**

Create a MySQL database and update `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/bookstore_db
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
```

**3. Build and run**
```bash
mvn clean install
mvn spring-boot:run
```

**4. Open your browser**
```
http://localhost:8080
```

---

## 🔑 Default Accounts (for testing)

| Role | Username | Password |
|---|---|---|
| Admin | admin@bookstore.com | admin123 |
| User | user@bookstore.com | user123 |

> ⚠️ Update these credentials before deploying to production.

---

## 📸 Screenshots

> *(Add screenshots of your app here)*

| Home Page | Book Detail | Search & Filter |
|---|---|---|
| ![home](screenshots/home.png) | ![detail](screenshots/detail.png) | ![search](screenshots/search.png) |

---

## 🔒 Security Implementation

- Password hashing with **BCryptPasswordEncoder**
- Role-based access control via **Spring Security**
- Session persistence with **Spring Session**
- CSRF protection enabled by default
- Protected admin routes with `antMatchers` / `requestMatchers`

---

## 🗄️ Database Schema (ERD Overview)

```
User ──< Order >── Book
 │                  │
 └── Role       Category
```

**Main entities:** `User`, `Book`, `Category`, `Order`, `OrderDetail`

---

## 🚀 Roadmap

- [ ] Payment integration 
- [ ] REST API + React frontend
- [ ] Docker containerization
- [ ] Deploy to cloud (AWS / Railway)

---

## 👨‍💻 Author

**Nguy Quang Hùng**

- 📧 hungnguyquang435@gmail.com
- 🔗 [LinkedIn](https://www.linkedin.com/in/nguy-quang-hung-617085318/)
- 🎓 Posts and Telecommunications Institute of Technology (PTIT)

---

## 📄 License

This project is open source and available under the [MIT License](LICENSE).
