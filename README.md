<div align="center">
 
<img src="src/main/resources/static/css/logo.png" alt="Sky Student logo" width="120"/>
 
# 🎓 Sky Student
 
### Government job applications, forms & results — handled for you
 
*Don't understand the process? Submit your request, upload your documents, pay online — and our team does the rest.*
 
![Java](https://img.shields.io/badge/Java-11-ED8B00?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.7.2-6DB33F?logo=springboot&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-Database-4479A1?logo=mysql&logoColor=white)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-Templates-005F0F?logo=thymeleaf&logoColor=white)
![Razorpay](https://img.shields.io/badge/Razorpay-Payments-0C2451?logo=razorpay&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-Ready-2496ED?logo=docker&logoColor=white)
 
[About](#-about) • [Features](#-features) • [How it works](#-how-it-works) • [Tech stack](#-tech-stack) • [Getting started](#-getting-started) • [API](#-main-routes) • [Contact](#-contact)
 
</div>
 
---
 
## 📖 About
 
Applying for government jobs, exam forms, results and certificates is confusing: long document lists, unclear portals, payment steps and strict deadlines. One small mistake can mean rejection.
 
**Sky Student** is a web platform where a user picks a service, fills in the required details, uploads the required documents and pays online. The Sky Student team then processes the application on their behalf and updates the request status.
 
> **If you find the process hard to understand, contact us and we will process it for you.**
 
---
 
## ✨ Features
 
### 👤 For applicants
- 🔎 Browse available services with description, category, price and validity dates
- 📝 Dynamic request forms: each service defines its own required fields (optional or mandatory)
- 📎 Upload supporting documents (up to 150 MB per request)
- 💳 Secure online payment through **Razorpay**, with receipt generation
- 📜 Personal dashboard to view your submitted requests and their status
- 🔐 Registration and login
 
### 🛠 For admins
- ➕ Add services together with their custom required fields
- 📥 View all requests, filter by date range, and see pending requests
- 👥 Create staff users, enable or disable accounts
- 📌 Assign tasks to users and update request status
- 📂 Download the files attached to any request
- 💰 Set the initial/base price
- 🧹 Nightly scheduled job that removes expired services (past their end date)
- 📚 Swagger UI for API exploration (admin only)
 
### 📄 Policy pages
Contact Us, Cancellation & Refund, and Shipping & Delivery pages are included (required for payment gateway onboarding).
 
---
 
## 🔄 How it works
 
```
 Choose a      Fill the       Upload        Pay online      Team processes     Track status
 service   →   service form → documents →  (Razorpay)  →   your application → & get receipt
```
 
1. **Choose a service** from the home page.
2. **Fill in the form** with the fields that service requires.
3. **Upload documents** needed for the application.
4. **Pay** the service fee through Razorpay.
5. **We process it:** an admin assigns the task to a team member who completes your application.
6. **Track** progress and download your receipt.
 
---
 
## 🧰 Tech stack
 
| Layer | Technology |
|-------|-----------|
| Language | Java 11 |
| Framework | Spring Boot 2.7.2 (Web, Data JPA, Security, Validation, Cache) |
| Templates | Thymeleaf + Thymeleaf Spring Security extras |
| Database | MySQL |
| Payments | Razorpay Java SDK 1.4.3 |
| API docs | Springfox Swagger 2 |
| Frontend | HTML, CSS, JavaScript, jQuery 3.6 |
| Build | Maven (wrapper included) |
| Deployment | Docker (OpenJDK 11) |
 
---
 
## 📁 Project structure
 
```
sky-student/
├── src/main/java/com/skystudent/
│   ├── controller/        # Public, User, Admin, Service, RequestProcessing controllers
│   ├── service/           # Business logic, file storage, request processing
│   ├── repository/        # Spring Data JPA repositories
│   ├── entity/            # Users, Services, TaskRequested, Payment, Reciept, ...
│   ├── dto/               # Request/response objects
│   ├── securityConfig/    # Spring Security, user details, nightly scheduler
│   └── config/            # Converters
├── src/main/resources/
│   ├── templates/         # Thymeleaf pages (index, login, admin, user, ...)
│   ├── static/            # CSS, JS, images
│   └── application*.properties
├── Dockerfile
├── pom.xml
└── mvnw / mvnw.cmd
```
 
---
 
## 🚀 Getting started
 
### Prerequisites
- Java 11
- MySQL 8+
- A Razorpay account (test keys recommended for development)
 
### 1. Clone
```bash
git clone https://github.com/kanchansketch/sky-student.git
cd sky-student
```
 
### 2. Create the database
```sql
CREATE DATABASE skystudent;
```
Tables are created automatically (`spring.jpa.hibernate.ddl-auto=update`).
 
### 3. Configure
Set these in `src/main/resources/application-dev.properties`, or better, as environment variables. **Never commit real credentials.**
 
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/skystudent
spring.datasource.username=<your-db-user>
spring.datasource.password=<your-db-password>
 
razor.api.key=<your-razorpay-key-id>
razor.secret.key=<your-razorpay-key-secret>
```
 
The active profile is `dev` by default (`spring.profiles.active=dev`). Use `-Dspring.profiles.active=prod` for production.
 
### 4. Run
```bash
./mvnw spring-boot:run
```
Open **http://localhost:8052**
 
### 🐳 Run with Docker
```bash
./mvnw clean package -DskipTests
docker build -t sky-student .
docker run -p 8052:8052 sky-student
```
> Note: the `Dockerfile` copies `target/sky-student-1.jar`, while `pom.xml` is at version `1.8`. Update one of them so the jar name matches.
 
---
 
## 🔌 Main routes
 
| Area | Path | Access |
|------|------|--------|
| Home, services, contact, policy pages | `/`, `/contacts-us`, `/cancellation_and_refund`, `/shipping_and_delivery` | Public |
| Login / registration | `/login`, `/registration` | Public |
| Service APIs | `/service/**` | Public |
| Request & payment APIs | `/request_process/**` (`/save`, `/savefiles`, `/generateOrderId`, `/saveReciept`) | Public |
| Applicant dashboard | `/user/**` | Role `USER` |
| Admin panel & Swagger | `/admin/**`, `/swagger-ui.html` | Role `ADMIN` |
 
---
 
## 🗺 Roadmap
 
From the project's feature notes:
- [ ] Forgot password and profile update
- [ ] Saved applicant information
- [ ] Notifications
- [ ] Full application history
 
---
 
## 🤝 Contributing
 
1. Fork the repo
2. Create a branch: `git checkout -b feature/my-feature`
3. Commit: `git commit -m "Add my feature"`
4. Push and open a Pull Request
 
---
 
## 📞 Contact
 
**Need help with a government application, form or result? Contact us and we will process it for you.**
 
| | |
|---|---|
| 👤 **Developer** | [@kanchansketch](https://github.com/kanchansketch) |
| 📧 **Email** | _add your email_ |
| 📱 **Phone / WhatsApp** | _add your number_ |
 
---
 
## ⚠️ Disclaimer
 
Sky Student is an independent assistance service and is **not affiliated with any government body**. Official fees, rules and deadlines are set by the respective authorities.
 
---
 
<div align="center">
 
**Made with ❤️ to make government services simple for everyone.**
 
⭐ Star this repo if you find it useful!
 
</div>
 
