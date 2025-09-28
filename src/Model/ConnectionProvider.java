/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;
import java.sql.*;
/**
 *
 * @author suman
 */
public class ConnectionProvider {
        public static Connection getCon(){
        String url = "jdbc:mysql://localhost:3306/?user=root&password=Mysql@123";
        String dbName = "billingtests";

        try (Connection conn = DriverManager.getConnection(url);
             Statement stmt = conn.createStatement()) {

            // Create database if not exists
            String sql = "CREATE DATABASE IF NOT EXISTS " + dbName;
            stmt.executeUpdate(sql);
            System.out.println("Database checked/created successfully.");

            // Now connect to the database
            String dbUrl = "jdbc:mysql://localhost:3306/" + dbName + "?user=root&password=Mysql@123";
            try (Connection dbConn = DriverManager.getConnection(dbUrl)) {
                System.out.println("Connected to database: " + dbName);
                Statement st = dbConn.createStatement();
                st.execute("CREATE TABLE IF NOT EXISTS billing_details (bill_id INT PRIMARY KEY, cus_id INT, total_price INT, payment_mode VARCHAR(100), date_of_bill VARCHAR(10), time_of_bill VARCHAR(11))");
                st.execute("CREATE TABLE IF NOT EXISTS customer_details (cus_id INT NOT NULL AUTO_INCREMENT, cus_name VARCHAR(100), cus_number BIGINT NOT NULL UNIQUE, email VARCHAR(40), address VARCHAR(500), gender VARCHAR(10), PRIMARY KEY (cus_id))");
                st.execute("CREATE TABLE IF NOT EXISTS login_details (email VARCHAR(100), password VARCHAR(100), login_date VARCHAR(10), login_time VARCHAR(11))");
                st.execute("CREATE TABLE IF NOT EXISTS product_details (pId INT NOT NULL PRIMARY KEY, pName VARCHAR(100) NOT NULL, price INT, discription VARCHAR(200), status VARCHAR(10))");
                st.execute("CREATE TABLE IF NOT EXISTS purchase_details (per_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY, pro_id INT, cus_id INT, price INT, quantity INT, total_price INT) ");
                st.execute("CREATE TABLE IF NOT EXISTS staff_details (staff_id INT NOT NULL AUTO_INCREMENT, first_name VARCHAR(100) NOT NULL, last_name VARCHAR(100) DEFAULT NULL, phone_no VARCHAR(10) NOT NULL, date_of_brith VARCHAR(10) NOT NULL, Gender VARCHAR(10) NOT NULL, address VARCHAR(200) NOT NULL, email VARCHAR(100) NOT NULL, password VARCHAR(100) NOT NULL, date_of_join VARCHAR(10) DEFAULT NULL, PRIMARY KEY (staff_id), UNIQUE KEY user_name_UNIQUE (email), UNIQUE KEY phone_no_UNIQUE (phone_no))");
        
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    
        try{
            String dbUrl = "jdbc:mysql://localhost:3306/" + dbName + "?user=root&password=Mysql@123";
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(dbUrl);
            return con;
        }
        catch(Exception e){
            return null;
        }
        
    }
}
