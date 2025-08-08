package com.CSSSelector;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSSelectorExample {

	public static void main(String[] args) {
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
		//driver.findElement(By.cssSelector("#email")).sendKeys("livetech");
	
		//Tagname#idvalue
		WebElement username=driver.findElement(By.cssSelector("input#email"));
		username.sendKeys("Live");
		
		//Tagname.class
		//driver.findElement(By.cssSelector("input.inputtext")).sendKeys("Testing");
		
	   //Tagname[attribute='value']
		WebElement password=driver.findElement(By.cssSelector("input[placeholder='Password']"));
		password.sendKeys("Core Java");
		
		WebElement login=driver.findElement(By.cssSelector("button._42ft[name='login']"));
		login.click();
	}

}
