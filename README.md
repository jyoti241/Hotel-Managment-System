#  Hotel Management System

##  Project Overview

Hotel Management System is a Java-based desktop application designed to automate and streamline hotel operations. The system provides an efficient way to manage customer information, room allocation, reservations, employee records, check-in/check-out processes, and billing operations through a user-friendly graphical interface.
This project demonstrates the practical implementation of Object-Oriented Programming (OOP), Java Swing GUI development, JDBC database connectivity, and MySQL database management while simulating real-world hotel management operations.

---

##  Features

###  User Authentication

* Secure login system for hotel staff.
* Authorized access to hotel management functionalities.

###  Customer Management

* Add new customer records.
* View customer information.
* Update customer details.
* Manage guest profiles.

###  Room Management

* Add and manage hotel rooms.
* Track room availability.
* Update room status.
* Manage room pricing information.

###  Reservation System

* Book rooms for customers.
* Check room availability.
* Manage reservation records.
* Track customer bookings.

###  Check-In Management

* Register guest check-ins.
* Assign available rooms.
* Store check-in details securely.

###  Check-Out Management

* Process customer check-outs.
* Release occupied rooms automatically.
* Update room availability status.

###  Billing System

* Generate customer bills.
* Calculate room charges.
* Display payment details.
* Manage billing records.

###  Employee Management

* Add employee information.
* Manage staff records.
* Assign employees to departments.
* View employee details.

###  Department Management

* Manage hotel departments.
* Organize staff by department.
* Maintain departmental records.

###  Dashboard

* View hotel statistics.
* Monitor room occupancy.
* Access management modules quickly.

###  Exit System

* Safely close the application.
* Secure session termination.

---

##  Technologies Used

* **Java**
* **Java Swing**
* **Java AWT**
* **JDBC**
* **MySQL**
* **Object-Oriented Programming (OOP)**
* **Exception Handling**
* **IntelliJ IDEA / Eclipse**

---

##  Project Structure
Hotel-Managment-System/
│
├── src/
│   ├── Login.java
│   ├── Dashboard.java
│   ├── Reception.java
│   ├── AddCustomer.java
│   ├── AddRooms.java
│   ├── CheckIn.java
│   ├── CheckOut.java
│   ├── CustomerInfo.java
│   ├── Employee.java
│   ├── Department.java
│   ├── Conn.java
│   └── ...
│
├── README.md
├── Hotel Management.iml
│
└── out/


---

##  Installation & Setup

### Prerequisites

Before running the project, ensure you have:

* Java JDK 8 or above installed
* MySQL Server
* IntelliJ IDEA, Eclipse, or VS Code
* JDBC Driver
* Git (optional)

### Clone the Repository


git clone https://github.com/jyoti241/Hotel-Managment-System

### Open the Project

1. Open IntelliJ IDEA or Eclipse.
2. Select **Open Project**.
3. Navigate to the Hotel-Managment-System folder.
4. Import the project.

### Configure Database

Create a MySQL database:


CREATE DATABASE hotel_management;


Update database credentials in the connection file:


String url = "jdbc:mysql://localhost:3306/hotel_management";
String user = "root";
String password = "@Jyoti2003";

### Run the Application

Compile and run the project from your IDE.

Or run the main file:


javac Login.java
java Login

---

##  Usage

1. Launch the application.
2. Login using valid credentials.
3. Access the dashboard.
4. Manage rooms, customers, and employees.
5. Process check-ins and check-outs.
6. Generate bills and view records.
7. Exit the application securely.

### Sample Menu
=====================================
      HOTEL MANAGEMENT SYSTEM
=====================================

1. Add Customer
2. Manage Rooms
3. Check In
4. Check Out
5. Customer Information
6. Employee Management
7. Department Management
8. Billing
9. Exit

Enter Your Choice:


---

##  Concepts Demonstrated

This project helps understand:

* Classes and Objects
* Encapsulation
* Inheritance
* Polymorphism
* Java Swing GUI Development
* JDBC Database Connectivity
* MySQL Integration
* Event Handling
* Exception Handling
* CRUD Operations
* Real-Time Data Management

---

##  Project Objectives

* Automate hotel management operations.
* Reduce manual record maintenance.
* Improve customer management efficiency.
* Manage room occupancy effectively.
* Simplify billing and reservation processes.
* Apply Java programming concepts in a real-world application.

---

## Security Features

* User authentication system.
* Restricted access to hotel operations.
* Input validation.
* Secure database connectivity.
* Controlled access to management modules.

---

##  Future Enhancements

* Online Room Booking
* Payment Gateway Integration
* QR-Based Check-In
* Email Notifications
* SMS Alerts
* Advanced Reporting System
* Role-Based Access Control
* Cloud Database Integration
* Multi-Hotel Management Support
* Web-Based Application Version

---

##  Testing

The application has been tested for:

* Login Authentication
* Customer Registration
* Room Allocation
* Check-In Operations
* Check-Out Operations
* Employee Management
* Billing Calculations
* Room Availability Updates
* Database Connectivity
* Input Validation

---

##  Contribution

Contributions are welcome.

1. Fork the repository.
2. Create a feature branch.
3. Commit your changes.
4. Push to your branch.
5. Submit a Pull Request.

---

##  Author

**Jyoti Sharma**

Java Developer | Software Development Enthusiast

GitHub: https://github.com/jyoti241

---

##  License

This project is developed for educational and learning purposes.

Feel free to use, modify, and improve the project for personal, academic, and non-commercial use.

---

##  Support

If you found this project useful, please consider giving it a ⭐ on GitHub.

Your support helps motivate future development and improvements.
