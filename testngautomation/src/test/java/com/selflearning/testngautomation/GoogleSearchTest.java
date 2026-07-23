package com.selflearning.testngautomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

// Make sure BaseTest is in the same package or imported correctly
public class GoogleSearchTest extends BaseTest {

    @Test
    public void searchTest() {
        driver.get("https://www.google.com");
        driver.findElement(By.name("q")).sendKeys("TestNG Maven Selenium");
        driver.findElement(By.name("q")).submit();
        System.out.println("Search executed successfully!");
    }
}
