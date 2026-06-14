# Lost & Found Management System

A beautiful, modern desktop application built using **Java Swing**, **JDBC (Java Database Connectivity)**, and **MySQL**. This project is designed for B.Tech CSE 1st year students as a beginner-friendly database application showing standard CRUD (Create, Read, Update, Delete) operations.

---

## 🚀 Key Features

*   **Secure Authentication**: A sleek login and registration window with input validation.
*   **Modern Dashboard Layout**: Interactive sidebar navigation to switch panels without opening multiple windows.
*   **Real-time Statistics**: Shows total reports, active lost items, and active found items.
*   **Item Reporting**: Easy-to-use forms for reporting lost and found items.
*   **Advanced Search & Filtering**: Table view of all items with search, status filters (Lost/Found/All), and category filters.
*   **Access Control**: Users can only delete records they reported themselves, or log in as `admin` to delete any record.

---

## 🛠️ Project Structure

```text
Lost & Found/
│
├── src/                         # Java Source Code
│   ├── App.java                 # Entry point of the application
│   ├── DatabaseConnection.java  # JDBC helper to connect to MySQL
│   ├── User.java                # User model class
│   ├── Item.java                # Lost/Found Item model class
│   ├── LoginFrame.java          # Login and registration user interface
│   └── DashboardFrame.java      # Dashboard interface (Overview, Forms, Search table)
│
├── lib/                         # External Libraries
│   └── mysql-connector-j-8.0.33.jar  # JDBC MySQL database connector
│
├── db/                          # Database Scripts
│   └── schema.sql               # Database setup and sample seed records
│
├── bin/                         # Compiled Bytecode (.class files, generated automatically)
│
├── config.properties            # Database connection configuration properties
├── compile.bat                  # Script to compile Java files (UTF-8 compatible)
├── run.bat                      # Script to run the application
└── README.md                    # Project Documentation (this file)
```

---

## ⚙️ Setup and Installation

### 1. Database Setup
1. Open your **MySQL Workbench** or run the **MySQL Command Line Client**.
2. Run the SQL statements inside the [db/schema.sql](db/schema.sql) file to create the `lost_and_found_db` database, tables, and populate them with test data.
   - *Tip: You can open `db/schema.sql` in any text editor, copy all text, and paste it into your SQL editor, then execute.*

### 2. Configure Database Credentials
1. Open [config.properties](config.properties) in any text editor.
2. Edit the file to replace the database credentials with your local MySQL server configurations:
   ```properties
   db.url=jdbc:mysql://localhost:3306/lost_and_found_db
   db.user=root
   db.password=YOUR_MYSQL_PASSWORD_HERE
   ```
3. Save the file.

---

## 💻 Running the Application

This project includes automated scripts for compiling and running the application without needing complex IDE configurations.

1. **Step 1: Compile the Project**
   - Double-click on `compile.bat`.
   - This compiles all Java files into the `bin/` directory using UTF-8 encoding.
   - Ensure you see `[SUCCESS] Compilation completed successfully` in the command window.

2. **Step 2: Run the Application**
   - Double-click on `run.bat`.
   - The desktop GUI window will launch.

---

## 🔑 Default Credentials for Testing

To log in immediately without registering:
*   **Username**: `admin`
*   **Password**: `admin123`

*Alternatively, click "Create an account" on the login screen to register your own user.*
