🔗 URL Shortener Application

A secure and scalable URL Shortener Web Application built using Spring Boot and React, designed to generate short URLs, track click analytics, and manage links with user authentication.

🚀 Features

🔐 User Registration & Login (JWT Authentication)

🔗 Shorten long URLs into unique short links

📊 Click count tracking & analytics

👤 User-specific URL management

🔄 Redirect short URLs to original URLs

🛡️ Secure REST APIs with role-based access

⚡ Fast and scalable backend design

🛠️ Tech Stack
Backend

Java 17

Spring Boot

Spring Security + JWT

Spring Data JPA (Hibernate)

MySQL

RESTful APIs

Frontend

React.js

Axios

Tailwind CSS

React Router

Tools & Deployment

Git & GitHub

Maven

Postman

Docker (optional)

Render / Railway (Deployment)

📂 Project Structure
UrlShortnerApplication
│
├── backend
│   ├── controller
│   ├── service
│   ├── repository
│   ├── entity
│   ├── security
│   └── config
│
├── frontend
│   ├── src
│   ├── components
│   ├── pages
│   └── services
│
└── README.md

🔑 API Endpoints (Sample)
Method	Endpoint	Description
POST	/api/auth/register	Register new user
POST	/api/auth/login	User login
POST	/api/url/shorten	Create short URL
GET	/{shortUrl}	Redirect to original URL
GET	/api/url/my-urls	Get user URLs
🧠 System Design Highlights

Stateless authentication using JWT

Short URL generation using hashing & randomization

Database relations for users and URLs

Clean layered architecture (Controller → Service → Repository)

Exception handling and validation

⚙️ How to Run Locally
Backend
cd backend
mvn clean install
mvn spring-boot:run

Frontend
cd frontend
npm install
npm run dev

🧪 Testing

API testing using Postman

Validated authentication, redirection, and click tracking

📌 Future Enhancements

📈 Advanced analytics dashboard

🔗 Custom aliases for short URLs

🌍 Expiry dates for URLs

📱 QR code generation

☁️ Dockerized deployment

👨‍💻 Author

Yenugu Chenna Kesava Reddy
Java Full-Stack Developer

GitHub: https://github.com/Chenna000

LinkedIn: https://www.linkedin.com/in/yenugu-chenna-kesava-reddy/

⭐ If you like this project

Give it a ⭐ on GitHub — it helps a lot!
