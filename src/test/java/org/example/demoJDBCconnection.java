package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import java.sql.*;
import java.util.Scanner;

public class demoJDBCconnection {
    public static void main(String[] args) throws SQLException {

        String host = "localhost";
        String port = "3306";

        Connection con = DriverManager.getConnection(
                "jdbc:mysql://" + host + ":" + port + "/qadbt",
                "root", "root");

        System.out.println("Database connected successfully");

        Statement s = con.createStatement();

        ResultSet rs = s.executeQuery(
                "SELECT * FROM gitcredentials WHERE name='student'");

        while (rs.next()) {

            System.out.println("Name: " + rs.getString("name"));
            System.out.println("Username: " + rs.getString("username"));
            System.out.println("Password: " + rs.getString("password"));

            WebDriverManager.edgedriver().setup();
            WebDriver driver = new EdgeDriver();

            driver.get("https://github.com/login");
            driver.manage().window().maximize();

            driver.findElement(By.id("login_field"))
                    .sendKeys(rs.getString("username"));

            driver.findElement(By.id("password"))
                    .sendKeys(rs.getString("password"));

            System.out.println("Database details fetched successfully");
        }

        rs.close();
        s.close();
        con.close();

        System.out.println("Database connection closed");

        System.out.println("Press Enter to end the program");
        new Scanner(System.in).nextLine();
    }
}