package com.selflearning.testngautomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class LoginPageOne extends BaseTest {

	private  emailAddressLogin= By.id("input-email");
	
	LoginPageOne loginpage=new LoginPageOne();
	
	
	public WebElement loginEmailAddress()
	{
		return driver.findElement(emailAddressLogin);
	}
}
