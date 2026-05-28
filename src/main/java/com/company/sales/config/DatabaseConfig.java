/*
 * Author: Phạm Ngọc Hải
 * Date: 2026-05-28
 * Purpose: Database configuration constants
 */
package com.company.sales.config;

public class DatabaseConfig {
    // MySQL Configuration
    public static final String DB_HOST = "localhost";
    public static final int DB_PORT = 3306;
    public static final String DB_NAME = "company_sales_db";
    public static final String DB_USER = "root";
    public static final String DB_PASSWORD = ""; // Default XAMPP password is empty
    
    // JDBC URL
    public static final String DB_URL = String.format(
        "jdbc:mysql://%s:%d/%s?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC",
        DB_HOST, DB_PORT, DB_NAME
    );
}
