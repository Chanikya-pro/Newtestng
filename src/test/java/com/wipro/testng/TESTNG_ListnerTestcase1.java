package com.wipro.testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TESTNG_ListnerTestcase1 {
    
    // Use LogManager with current class
    private static final Logger log = LogManager.getLogger(TESTNG_ListnerTestcase1.class);

    @Test
    public void launchbrowser() {
        ChromeOptions chromeOptions = new ChromeOptions();
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver(chromeOptions);

        driver.get("https://the-internet.herokuapp.com/windows");
        log.info("Invoking the browser");
        driver.manage().window().maximize();
    }

    @Test
    public void login() throws InterruptedException {
        ChromeOptions chromeOptions = new ChromeOptions();
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver(chromeOptions);

        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        Thread.sleep(2000);
        log.info("Invoking the browser");

        WebElement username = driver.findElement(By.name("username"));
        log.info("Entering the username");
        username.sendKeys("Admin");

        Thread.sleep(2000);
        WebElement password = driver.findElement(By.xpath("//input[@name = 'password']"));
        log.info("Entering the password");
        password.sendKeys("admin123");

        Thread.sleep(2000);
        WebElement loginbutton = driver.findElement(By.xpath("//button[@type = 'submit']"));
        loginbutton.click();
        Thread.sleep(2000);
    }
}
