
package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Scanner;

public class invalidlogin {
    public static void main(String[] args) throws IOException {

        WebDriverManager.edgedriver().setup();
        WebDriver driver = new EdgeDriver();

        driver.get("https://github.com/login");
        driver.manage().window().maximize();

        driver.findElement(By.id("login_field"))
                .sendKeys("sunig0805");

        driver.findElement(By.id("password"))
                .sendKeys("WrongPassword123");

        driver.findElement(By.name("commit")).click();

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(15));

        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//*[contains(text(),'Incorrect username or password')]")
            ));

            System.out.println("Invalid credentials detected");
            System.out.println("Test Passed");

        } catch (TimeoutException e) {
            System.out.println("Invalid credentials not verified");
            System.out.println("Test Failed");
        }

        TakesScreenshot ts = (TakesScreenshot) driver;
        File file = ts.getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(file, new File("./Screenshots/Image2.png"));

        System.out.println("Screenshot captured successfully");

        System.out.println("Press Enter to end the program");
        new Scanner(System.in).nextLine();
    }
}
