package com.selflearning.testngautomation;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginPage {
	protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }
    
    @Test(groups= {"launchPage"})
    public void launchBrowser() throws InterruptedException
    {
    	driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
    	Thread.sleep(1000);
    }
   
    @Test
    public void emailAddressLogin() throws InterruptedException
    {
    	driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
    	Thread.sleep(1000);
    	
    	
    	
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

}
