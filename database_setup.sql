-- SQL Server Database Setup Script for Customer Management System
-- Run this script in SQL Server Management Studio (SSMS)

-- Create database if it doesn't exist
IF NOT EXISTS (SELECT name FROM sys.databases WHERE name = 'BankCustomerDB')
BEGIN
    CREATE DATABASE BankCustomerDB;
    PRINT 'Database BankCustomerDB created successfully.';
END
ELSE
BEGIN
    PRINT 'Database BankCustomerDB already exists.';
END

-- Use the database
USE BankCustomerDB;

-- Create the customer table (tbKhachhang)
IF NOT EXISTS (SELECT * FROM sysobjects WHERE name='tbKhachhang' AND xtype='U')
BEGIN
    CREATE TABLE tbKhachhang (
        SoTaiKhoan VARCHAR(20) PRIMARY KEY,
        HoTen NVARCHAR(100) NOT NULL,
        GioiTinh NVARCHAR(10) CHECK (GioiTinh IN (N'Nam', N'Nữ')),
        DiaChi NVARCHAR(200),
        SoDuTaiKhoan VARCHAR(50)
    );
    PRINT 'Table tbKhachhang created successfully.';
END
ELSE
BEGIN
    PRINT 'Table tbKhachhang already exists.';
END

-- Insert sample data
INSERT INTO tbKhachhang (SoTaiKhoan, HoTen, GioiTinh, DiaChi, SoDuTaiKhoan) VALUES
('STK001', N'Nguyễn Văn An', N'Nam', N'123 Đường ABC, Quận 1, TP.HCM', '5000000'),
('STK002', N'Trần Thị Bình', N'Nữ', N'456 Đường XYZ, Quận 2, TP.HCM', '7500000'),
('STK003', N'Lê Minh Cường', N'Nam', N'789 Đường DEF, Quận 3, TP.HCM', '3200000');

PRINT 'Sample data inserted successfully.';

-- Display all records
SELECT * FROM tbKhachhang;

PRINT 'Database setup completed successfully!';
