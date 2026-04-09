# 🏥 Hospital Management System (HMS)

A comprehensive **Java-based desktop application** designed to automate hospital operations and manage data efficiently using a **MySQL** backend.

---

## 📖 1. Introduction
This project presents a robust Hospital Management System (HMS) developed to handle various aspects of hospital administration. From patient registration to ambulance tracking, the system aims to streamline operations, reduce manual errors, and enhance the overall efficiency of healthcare facilities.

## ❗ 2. Problem Statement
Traditional manual record-keeping in hospitals is prone to errors, data loss, and slow processing times. This HMS addresses these issues by providing a centralized digital platform to manage patient records, staff information, and resource allocation in real-time.

## 🎯 3. Objectives
* **Automation:** To digitize and automate administrative hospital processes.
* **Data Integrity:** To securely manage patient and employee records using MySQL.
* **User Experience:** To provide an intuitive GUI for managing rooms, admissions, and emergency services.

## 🛠 4. Tools and Technologies Used
* **Language:** Java (JDK 11+)
* **GUI Framework:** Java Swing
* **Database:** MySQL
* **Libraries:** * `rs2xml.jar` (For populating JTables)
    * `mysql-connector-java` (JDBC Driver)
* **IDE:** IntelliJ IDEA / Eclipse

---

## 🏗 5. System Design & Architecture

### **Architecture Overview**
* **Frontend:** Interactive Java Swing forms (Login, Reception, Patient Entry).
* **Backend:** MySQL Database for persistent storage.
* **Controller:** A dedicated `conn` class to manage JDBC connectivity and SQL execution.

### **Key Class Modules**
| Class | Description |
| :--- | :--- |
| **Login** | Authenticates user credentials to secure the system. |
| **Reception** | The main dashboard and navigation hub. |
| **NEW_PATIENT** | Handles the intake and registration of new patients. |
| **Employee_info** | Manages and displays hospital staff data. |
| **Room / SearchRoom** | Manages room categories and real-time availability. |
| **Ambulance** | Tracks and assigns ambulance units for emergencies. |
| **patient_discharge** | Manages the final checkout and database update for patients. |

---

## 🚀 6. Implementation Details
1. **Authentication:** A secure login gate that verifies users against the database.
2. **Data Management:** Direct CRUD operations for patients, employees, and assets.
3. **Dynamic Tables:** Uses `rs2xml.jar` to instantly render SQL ResultSets into readable Swing `JTable` components.
4. **Room Tracking:** Integrated search functionality to filter rooms by availability and type.

## 📊 7. Results and Analysis
* **Functional Success:** Successfully implemented all core modules including login, room management, and patient registration.
* **Performance:** Achieved real-time database interaction with minimal latency.
* **Scalability:** The modular OOP approach allows for future modules like "Pharmacy" or "Billing" to be added easily.

---

## ⚙️ 8. Setup Instructions

### **Prerequisites**
* Installed JDK 11 or higher.
* MySQL Server installed and running.

### **Installation**
1. **Clone the repository:**
   ```bash
   git clone [https://github.com/uzairali12/Hospital-Mangement-System.git](https://github.com/uzairali12/Hospital-Mangement-System.git)
