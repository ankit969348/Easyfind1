# 📱 EasyFind

> An Android application developed during my **Android Development Internship (April 2023 – July 2023)** while pursuing **Bachelor of Computer Applications (BCA)**. The application helps users easily discover educational institutions and student-related services through a simple and user-friendly interface.

---

# 📌 About the Project

EasyFind is an Android application built using **Kotlin** in **Android Studio**. The primary objective of the project is to provide students with a centralized platform where they can easily search and explore educational institutions and nearby student services.

The application categorizes schools, colleges, institutes, and lodges, making it easier for users to find relevant information from a single application.

This project was developed as part of my Android Development Internship, where I gained hands-on experience in Android application development, database management, UI design, and project organization.

---

# 📅 Internship Details

**Project Type:** Android Development Internship Project form CloudSoft Technology.

**Duration:** April 2023 – July 2023

**Academic Qualification During Internship:** Bachelor of Computer Applications (BCA)

This project helped me understand the complete Android application development lifecycle, including UI design, authentication, local database integration, Gradle configuration, and application deployment.

---

# ✨ Features

- User Registration
- User Login
- SQLite Authentication
- Search Interface
- Dashboard
- Schools Listing
- Government Schools
- Private Schools
- Colleges
- Government Colleges
- Private Colleges
- Institutes
- Lodges
- Offers Section
- Simple Navigation
- Material Design UI
- View Binding
- User-friendly Interface

---

# 🏗 Project Architecture

```
EasyFind
│
├── Splash Screen
│
├── Login
│
├── Registration
│
├── Dashboard
│
├── Schools
│     ├── Government Schools
│     └── Private Schools
│
├── Colleges
│     ├── Government Colleges
│     └── Private Colleges
│
├── Institutes
│
├── Lodges
│
├── Offers
│
└── Search
```

---

# 🛠 Technology Stack

| Technology | Purpose |
|------------|----------|
| Kotlin | Programming Language |
| Android Studio | IDE |
| SQLite | Local Database |
| Firebase Authentication | Authentication Dependency |
| View Binding | UI Binding |
| Material Design | UI Components |
| Android SDK | Android Development |
| Gradle | Build System |

---

# 📂 Project Structure

```
EasyFind
│
├── app
│   ├── java
│   │      ├── activities
│   │      ├── adapters
│   │      ├── database
│   │      ├── models
│   │      └── utilities
│   │
│   ├── res
│   │      ├── drawable
│   │      ├── layout
│   │      ├── mipmap
│   │      ├── values
│   │      └── xml
│   │
│   └── AndroidManifest.xml
│
├── Gradle Files
│
└── Firebase Configuration
```

---

# 🔐 Authentication

The application provides secure user authentication using SQLite.

Current implementation includes:

- User Registration
- User Login
- User Validation
- Local Credential Storage

Firebase Authentication dependency has also been added for future implementation.

---

# 💾 Database

SQLite Database stores the following information:

- Username
- Mobile Number
- Password

Database Operations:

- Insert User
- Validate Login
- Read User Details

---

# 📱 Application Workflow

```
Splash Screen
        │
        ▼
Login / Register
        │
        ▼
Dashboard
        │
 ┌──────┼───────────────┐
 │      │               │
 ▼      ▼               ▼

Schools  Colleges   Institutes

        │

        ▼

     Lodges

        │

        ▼

      Offers

        │

        ▼

      Search
```

---

# 🚀 Installation

Clone the repository

```bash
git clone https://github.com/yourusername/EasyFind.git
```

Open the project in Android Studio.

Sync Gradle files.

Run the application on an emulator or Android device.

---

# 📦 Dependencies

- AndroidX
- Kotlin
- Material Design
- SQLite
- Firebase Authentication
- View Binding

---

# 📷 Screenshots

Create a folder named **screenshots** and add application images.

```
screenshots/

splash.png

login.png

register.png

dashboard.png

schools.png

colleges.png

institutes.png

lodges.png

offers.png
```

Example

```markdown
## Dashboard

![Dashboard](screenshots/dashboard.png)
```

---

# 🎯 Skills Learned

During this internship project, I gained practical experience in:

- Android App Development
- Kotlin Programming
- SQLite Database
- User Authentication
- Android Activity Lifecycle
- View Binding
- Material Design
- Android Project Structure
- Gradle Build System
- UI/UX Design Principles

---

# 🔮 Future Improvements

Some features that can be added in future versions:

- Google Maps Integration
- GPS Navigation
- Firebase Firestore
- Cloud Database
- Push Notifications
- Image Upload
- Student Reviews
- Ratings
- Favorites
- Dark Mode
- Advanced Search Filters

---

# 📖 Learning Outcome

This project strengthened my understanding of Android application development by giving me practical exposure to:

- Android Studio
- Kotlin
- SQLite
- Authentication
- UI Design
- Project Architecture
- Version Control
- Debugging
- Application Deployment

---

# 👨‍💻 Developer

**Ankit Kumar Soni**

MCA (Cyber Security)

Former BCA Student

Android & Cyber Security Enthusiast

This project was originally developed during my **Android Development Internship (April 2023 – July 2023)** while pursuing **Bachelor of Computer Applications (BCA)** and is maintained here as part of my software development portfolio.

---

# 🤝 Contributing

Contributions, suggestions, and improvements are always welcome.

Feel free to fork the repository and create a pull request.

---

# 📄 License

This project is intended for educational, learning, and portfolio purposes.

---

# ⭐ Support

If you found this project useful, consider giving this repository a ⭐ on GitHub.

It motivates me to continue building and sharing more projects.
