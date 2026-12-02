package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class autologin {
    public static void main(String[] args) {

        System.out.println("GitHub Login Verification");

        WebDriverManager.edgedriver().setup();
        WebDriver driver = new EdgeDriver();

        driver.get("https://github.com/login");
        driver.manage().window().maximize();

        driver.findElement(By.id("login_field"))
                .sendKeys("sunig0805");

        driver.findElement(By.id("password"))
                .sendKeys("Valli@082005");

        driver.findElement(By.name("commit")).click();

        System.out.println("Login credentials submitted");

        //driver.close();
    }
}