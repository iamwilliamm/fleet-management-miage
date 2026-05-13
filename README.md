# 🚗 Fleet Management System - MIAGE Holding

> Enterprise JavaFX application for comprehensive vehicle fleet management.

[![Java](https://img.shields.io/badge/Java-17-ED8B00?style=flat&logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![JavaFX](https://img.shields.io/badge/JavaFX-17-ED8B00?style=flat&logo=java&logoColor=white)](https://openjfx.io/)
[![MySQL](https://img.shields.io/badge/MySQL-8.0-4479A1?style=flat&logo=mysql&logoColor=white)](https://www.mysql.com/)
[![Maven](https://img.shields.io/badge/Maven-3.8+-C71A36?style=flat&logo=apache-maven&logoColor=white)](https://maven.apache.org/)

## 📋 Overview

Fleet Management System is an enterprise-grade JavaFX application designed for MIAGE Holding to manage their vehicle fleet operations. The system provides complete lifecycle management from vehicle acquisition to disposal, including mission tracking, insurance management, and maintenance scheduling.

### ✨ Key Features

- 🚙 **Vehicle Management**
  - Complete vehicle lifecycle tracking (acquisition to disposal)
  - Vehicle details (make, model, year, VIN, registration)
  - Status tracking (available, in-mission, maintenance, retired)
  - Document management (registration, insurance, technical inspection)

- 📋 **Mission Management**
  - Mission assignment and tracking
  - Driver and vehicle allocation
  - Route planning and monitoring
  - Mission history and reporting
  - Real-time status updates

- 🛡️ **Insurance & Compliance**
  - Insurance policy management
  - Expiration alerts and notifications
  - Technical inspection scheduling
  - Compliance tracking and reporting
  - Document archiving

- 🔧 **Maintenance & Repairs**
  - Preventive maintenance scheduling
  - Repair tracking and history
  - Cost management and budgeting
  - Service provider management
  - Parts inventory tracking

- 📊 **Analytics & Reporting**
  - Statistical dashboards
  - Fleet utilization reports
  - Cost analysis and trends
  - Performance metrics
  - Custom report generation

- 👥 **User Management**
  - Multi-role access control (Admin, Manager, User)
  - User activity logging
  - Permission management
  - Secure authentication

## 🛠️ Tech Stack

- **Language:** Java 17
- **UI Framework:** JavaFX 17
- **Database:** MySQL 8.0
- **Build Tool:** Maven 3.8+
- **IDE:** IntelliJ IDEA
- **UI Design:** Scene Builder
- **Architecture:** MVC (Model-View-Controller)

## 📁 Project Structure

```
Projet_Java_ING2_2026/
├── src/main/java/com/miageholding/gestionparc/
│   ├── model/              # Data models
│   │   ├── Vehicule.java
│   │   ├── Mission.java
│   │   ├── Assurance.java
│   │   ├── Reparation.java
│   │   └── Utilisateur.java
│   ├── dao/                # Data Access Objects
│   │   ├── VehiculeDAO.java
│   │   ├── MissionDAO.java
│   │   ├── AssuranceDAO.java
│   │   └── HistoriqueDAO.java
│   ├── service/            # Business logic
│   │   ├── VehiculeService.java
│   │   ├── MissionService.java
│   │   └── NotificationService.java
│   ├── controller/         # JavaFX controllers
│   │   ├── LoginController.java
│   │   ├── AccueilController.java
│   │   ├── VehiculesController.java
│   │   └── MissionsController.java
│   └── util/              # Utilities
│       ├── DatabaseUtil.java
│       └── ValidationUtil.java
├── src/main/resources/
│   ├── views/             # FXML files
│   │   ├── login.fxml
│   │   ├── accueil.fxml
│   │   ├── vehicules.fxml
│   │   └── missions.fxml
│   ├── css/              # Stylesheets
│   │   └── styles.css
│   ├── images/           # Images and icons
│   └── schema.sql        # Database schema
├── docs/                 # Documentation
│   ├── MANUEL_UTILISATEUR.md
│   └── MANUEL_INSTALLATION.md
├── pom.xml              # Maven configuration
└── README.md
```

## 🚀 Getting Started

### Prerequisites

- **Java Development Kit (JDK) 17** or higher
- **Maven 3.8+**
- **MySQL 8.0+**
- **IntelliJ IDEA** (recommended) or any Java IDE
- **Scene Builder** (optional, for UI editing)

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/iamwilliamm/fleet-management-miage.git
   cd fleet-management-miage
   ```

2. **Set up MySQL database**
   ```bash
   # Create database
   mysql -u root -p
   CREATE DATABASE gestion_parc;
   
   # Import schema
   mysql -u root -p gestion_parc < src/main/resources/schema.sql
   ```

3. **Configure database connection**
   
   Edit `dbconfig.properties`:
   ```properties
   db.url=jdbc:mysql://localhost:3306/gestion_parc
   db.username=your_username
   db.password=your_password
   ```

4. **Build and run**
   ```bash
   # Build the project
   mvn clean install
   
   # Run the application
   mvn javafx:run
   ```

### Default Credentials

**Administrator:**
- Login: `admin`
- Password: `admin123`

**Regular User:**
- Login: `user`
- Password: `user123`

⚠️ **Important:** Change default passwords after first login!

## 📸 Screenshots

### Login Screen
Secure authentication interface with role-based access.

### Dashboard
Overview of fleet status, active missions, and key metrics.

### Vehicle Management
Complete vehicle information and lifecycle tracking.

### Mission Tracking
Real-time mission monitoring and assignment.

## 🗄️ Database Schema

Main tables:
- `vehicules` - Vehicle information and status
- `missions` - Mission records and assignments
- `assurances` - Insurance policies and coverage
- `visites_techniques` - Technical inspection records
- `reparations` - Maintenance and repair history
- `utilisateurs` - User accounts and roles
- `affectations` - Vehicle-user assignments
- `historique` - Activity audit trail

## 🔐 Security Features

- **Authentication:** Secure login with password hashing
- **Authorization:** Role-based access control (RBAC)
- **Audit Trail:** Complete activity logging
- **Data Validation:** Input validation and sanitization
- **Session Management:** Secure user sessions

## 📦 Dependencies

```xml
<dependencies>
    <!-- JavaFX -->
    <dependency>
        <groupId>org.openjfx</groupId>
        <artifactId>javafx-controls</artifactId>
        <version>17.0.2</version>
    </dependency>
    <dependency>
        <groupId>org.openjfx</groupId>
        <artifactId>javafx-fxml</artifactId>
        <version>17.0.2</version>
    </dependency>
    
    <!-- MySQL Connector -->
    <dependency>
        <groupId>mysql</groupId>
        <artifactId>mysql-connector-java</artifactId>
        <version>8.0.33</version>
    </dependency>
    
    <!-- Logging -->
    <dependency>
        <groupId>org.slf4j</groupId>
        <artifactId>slf4j-api</artifactId>
        <version>2.0.7</version>
    </dependency>
</dependencies>
```

## 🎯 Use Cases

1. **Fleet Manager**
   - Monitor entire fleet status
   - Assign vehicles to missions
   - Track maintenance schedules
   - Generate reports

2. **Driver/User**
   - View assigned missions
   - Report vehicle issues
   - Update mission status
   - Access vehicle documents

3. **Administrator**
   - Manage users and permissions
   - Configure system settings
   - Access audit logs
   - Generate analytics

## 🐛 Troubleshooting

**Database connection failed:**
```bash
# Check MySQL service is running
sudo systemctl status mysql

# Verify credentials in dbconfig.properties
# Ensure database exists and schema is imported
```

**JavaFX runtime error:**
```bash
# Ensure JavaFX SDK is properly configured
# Check Maven dependencies are resolved
mvn dependency:resolve
```

**Build errors:**
```bash
# Clean and rebuild
mvn clean install -U
```

## 📈 Future Enhancements

- [ ] Mobile app integration
- [ ] GPS tracking integration
- [ ] Fuel consumption monitoring
- [ ] Automated maintenance alerts
- [ ] Advanced analytics with ML
- [ ] Multi-language support
- [ ] Cloud deployment

## 🤝 Contributing

This is an academic project for MIAGE ING2 2025-2026. Contributions and suggestions are welcome!

## 📝 License

This project is developed for educational purposes at MIAGE Holding.

## 👨‍💻 Author

**William KOUASSI**
- GitHub: [@iamwilliamm](https://github.com/iamwilliamm)
- Email: kdcwilliam@gmail.com

## 🏢 Organization

**MIAGE Holding**
- Industry: Fleet Management & Logistics

## 🙏 Acknowledgments

- MIAGE Program - ING2 2025-2026
- JavaFX Community
- MySQL Community
- Open Source Contributors

---

<div align="center">

**Built with ☕ for MIAGE Holding**

</div>
