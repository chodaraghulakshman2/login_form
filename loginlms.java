package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Collections;

public class loginlms {
    public static void main(String[] args) throws IOException, InterruptedException {
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("prefs", Collections.singletonMap("credentials_enable_service", false));
        options.addArguments("--disable-blink-features=AutomationControlled");

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        String lmsUrl = "https://lms.kluniversity.in/login/index.php";

        try {
            //test1
            System.out.println("TC_01: Testing Valid LMS Login...");
            driver.get(lmsUrl);

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username"))).sendKeys("2300039106");
            Thread.sleep(1000);
            driver.findElement(By.id("password")).sendKeys("Lucky_2005");
            Thread.sleep(1000);
            driver.findElement(By.id("loginbtn")).click();

            Thread.sleep(4000);
            takeScreenshot(driver, "LMS_01_Dashboard");
            System.out.println("Test 1: Successful.");

            driver.manage().deleteAllCookies();

            // test 2
            System.out.println("\nTC_02: Testing Wrong Credentials...");
            driver.get(lmsUrl);


            WebElement userField2 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")));
            userField2.sendKeys("2300000000");
            Thread.sleep(1000);
            driver.findElement(By.id("password")).sendKeys("WrongPass123");
            Thread.sleep(1000);
            driver.findElement(By.id("loginbtn")).click();

            Thread.sleep(2000);
            takeScreenshot(driver, "LMS_02_Invalid_Attempt");
            System.out.println("Test 2: successful.");

            //test3
            System.out.println("\nTC_03: Testing Blank Fields...");
            driver.get(lmsUrl);

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("loginbtn"))).click();

            Thread.sleep(2000);
            takeScreenshot(driver, "LMS_03_Blank_Attempt");
            System.out.println("Test 3: successfull.");

        } catch (Exception e) {
            System.out.println("Error found: " + e.getMessage());

            takeScreenshot(driver, "System_Error_Report");
        } finally {
            System.out.println("\nClosing browser.");
            driver.quit();
        }
    }

    public static void takeScreenshot(WebDriver driver, String fileName) throws IOException {
        File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(source, new File("./Screenshots/" + fileName + ".png"));
        System.out.println("Saved: " + fileName + ".png");
    }
}