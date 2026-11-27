# Group Calendar

A collaborative web application built with **Spring Boot** and **FullCalendar** that allows users to manage shared calendars within different groups, track team events, and collaborate seamlessly.

## 🚀 Features

* **User Authentication & Registration:** Secure sign-up and login powered by Spring Security.
* **Group Management:** Create custom groups and add other registered users as members.
* **Interactive Calendar:** Integrated with **FullCalendar 6** supporting month, week, and day views.
* **Collective View ("All Events"):** A unified calendar view showing events across all groups the user belongs to.
* **Event Creation:** Easily add standard or all-day events directly to specific groups.

## 🛠️ Tech Stack

* **Backend:** Java, Spring Boot, Spring Security, Spring Data JPA, Hibernate
* **Frontend:** Thymeleaf, HTML5, CSS3, JavaScript, FullCalendar
* **Database:** Relational Database (H2 / MySQL / PostgreSQL)
* **Build Tool & Utilities:** Maven, Lombok

## 📂 Project Structure

* `controllers/` – MVC and REST endpoints (`CalendarController`, `GroupController`, `EventController`)
* `entity/` – JPA Database Entities (`User`, `Group`, `Event`)
* `repositories/` – Spring Data JPA Repositories
* `configs/` – Security configuration and initial data loaders (`DataInitializer`)
* `templates/` – Thymeleaf views (`calendar.html`, `registration.html`, `login.html`)

## ⚙️ Getting Started & Running

1. Clone the repository to your local machine.
2. Build and run the application using Maven:
   ```bash
   ./mvnw spring-boot:run