package com.TextNBox;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TextBoxExample {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\10 AM Batch\\CoreJavaPrograms\\BrowserDriverFiles\\chromedriver.exe");
	ChromeDriver driver=new ChromeDriver();
	driver.get("https://www.facebook.com/");
	driver.manage().window().maximize();
	WebElement userName=driver.findElement(By.id("email"));
	userName.sendKeys("Livetech");
	
	WebElement password=driver.findElement(By.id("pass"));
	password.sendKeys("Livetech123@gmail.com");
	
	String user=userName.getAttribute("value");
	System.out.println(user);
	
	String pass=password.getAttribute("value");
	System.out.println(pass);
	
	WebElement forgot=driver.findElement(By.linkText("Forgotten password?"));
	String forgetten=forgot.getText();
	System.out.println(forgetten);
	
	String obj=forgot.getAttribute("href");
	System.out.println(obj);
	
	String obj1=userName.getAttribute("type");
	System.out.println(obj1);
	
	String obj2=password.getAttribute("id");
	System.out.println(obj2);
	
	if(userName.equals(password))
	{
		System.out.println("true");
	}
	else
	{
		System.out.println("false");
	}
	
	
	
	}

}
