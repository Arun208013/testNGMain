package com.selflearning.testngautomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class GoogleSearchPOMTest {
    private WebDriver driver;
    private By searchBox = By.name("q");

    public GoogleSearchPOMTest(WebDriver driver) {
        this.driver = driver;
    }

    public void search(String text) {
        driver.findElement(searchBox).sendKeys(text);
        driver.findElement(searchBox).submit();
    }
}
