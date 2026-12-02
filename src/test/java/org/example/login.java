package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class login {
    public static void main(String[] args) {

        System.out.println("GitHub Login Automation");

        WebDriverManager.edgedriver().setup();
        WebDriver driver = new EdgeDriver();

        driver.get("https://github.com/login");
        driver.manage().window().maximize();

        driver.findElement(By.id("login_field"))
                .sendKeys(System.getenv("GITHUB_USERNAME"));

        driver.findElement(By.id("password"))
                .sendKeys(System.getenv("GITHUB_PASSWORD"));

        System.out.println("Username and password entered successfully");

        //driver.close();
    }
}