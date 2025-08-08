package com.VisibilityOfAnWebElement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class VisibilityOfAnWebElementExample {

	public static void main(String[] args) {

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\10 AM Batch\\CoreJavaPrograms\\BrowserDriverFiles\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://login.salesforce.com/");
		driver.manage().window().maximize();
		
	WebElement UserName=driver.findElement(By.id("username"));
	boolean displayed=UserName.isDisplayed();
	System.out.println(displayed);
	UserName.sendKeys("Livetech");
	
	WebElement Password=driver.findElement(By.id("password"));
	boolean enabled=Password.isEnabled();
	System.out.println(enabled);
	Password.sendKeys("Livetech345@gmail.com");
	
	WebElement remember=driver.findElement(By.id("rememberUn"));
	boolean selected=remember.isSelected();
	System.out.println(selected);
	remember.click();
	boolean select=remember.isSelected();
	System.out.println(select);
	}

}
