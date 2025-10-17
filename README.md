# Customer Management System (Hệ thống Quản lý Khách hàng Ngân hàng)

## Project Overview
This is a Java Swing desktop application for managing bank customers with SQL Server database integration.

## Prerequisites
1. Java JDK 8 or higher
2. SQL Server (Express or Standard)
3. SQL Server Management Studio (SSMS)
4. SQL Server JDBC Driver

## Database Setup
1. Open SQL Server Management Studio (SSMS)
2. Connect to your SQL Server instance
3. Open and execute the `database_setup.sql` file to create the database and tables
4. The script will create:
   - Database: `BankCustomerDB`
   - Table: `tbKhachhang` with sample data

## JDBC Driver Setup
1. Download the Microsoft JDBC Driver for SQL Server from:
   https://docs.microsoft.com/en-us/sql/connect/jdbc/download-microsoft-jdbc-driver-for-sql-server
2. Extract the downloaded file
3. Copy `mssql-jdbc-x.x.x.jre8.jar` (or appropriate version) to the `lib` folder in this project

## Configuration
1. Edit `DatabaseConnection.java` and update the connection parameters:
   ```java
   private static final String DB_URL = "jdbc:sqlserver://localhost:1433;databaseName=BankCustomerDB;encrypt=false";
   private static final String DB_USER = "your_username"; // Change to your SQL Server username
   private static final String DB_PASSWORD = "your_password"; // Change to your SQL Server password
   ```

## Compilation and Running
1. Use the provided batch files:
   - `compile.bat` - Compiles the Java files with JDBC driver
   - `run.bat` - Runs the application

2. Or manually compile:
   ```cmd
   javac -cp "lib\*" src\*.java -d out
   java -cp "out;lib\*" Main
   ```

## Features
- Add new customers (Thêm khách hàng)
- Edit customer information (Sửa thông tin)
- Delete customers (Xóa khách hàng)
- View all customers in a table
- Refresh form (Làm mới)

## Application Components
- **Person.java**: Base class for person information
- **Khachhang.java**: Customer class extending Person
- **DatabaseConnection.java**: Database operations handler
- **CustomerManagementGUI.java**: Main GUI application
- **Main.java**: Application entry point

## Database Schema
Table: `tbKhachhang`
- SoTaiKhoan (VARCHAR(20), Primary Key): Account Number
- HoTen (NVARCHAR(100)): Full Name
- GioiTinh (NVARCHAR(10)): Gender (Nam/Nữ)
- DiaChi (NVARCHAR(200)): Address
- SoDuTaiKhoan (VARCHAR(50)): Account Balance

## Troubleshooting
1. If connection fails, check:
   - SQL Server is running
   - Database name is correct
   - Username/password are correct
   - JDBC driver is in the lib folder

2. If compilation fails:
   - Ensure JDBC driver is downloaded and placed in lib folder
   - Check Java version compatibility
# JAVA_TLU
