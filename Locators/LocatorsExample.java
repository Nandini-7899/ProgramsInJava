package com.Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsExample {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\10 AM Batch\\CoreJavaPrograms\\BrowserDriverFiles\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		//id
		//Method 1
		//driver.findElement(By.id("email")).sendKeys("Livetech");
		
		//Method 2
//		WebElement userName=driver.findElement(By.id("email"));
//		userName.sendKeys("Testing");
		
		//Method 3
//		String userName="Manual Testing";
//		By user=By.id("email");
//		WebElement user1=driver.findElement(user);
//		user1.sendKeys(userName);
		
		//Name
		//driver.findElement(By.name("email")).sendKeys("Core Java");
		
		//Class Name
		WebElement email=driver.findElement(By.className("inputtext"));
		email.sendKeys("Automation");
		
		//TagName
		//List<WebElement>links=driver.findElements(By.tagName("a"));
//		int link=links.size();
//		System.out.println(link);
		//System.out.println(links.size());
		
		//linktext
		
		//driver.findElement(By.linkText("Forgotten password?")).click();
		
		//partialLinkText
		
		//driver.findElement(By.partialLinkText("Forgotten")).click();
		
	//driver.findElement(By.partialLinkText("password?")).click();
		
		//driver.findElement(By.partialLinkText("?")).click();
		//driver.findElement(By.partialLinkText("Forgotten password?")).click();
	
	//Xpath
//		WebElement password=driver.findElement(By.xpath("/html/body/div[1]/div[1]/div[1]/div/div/div/div[2]/div/div[1]/form/div[1]/div[2]/div/input"));
//		password.sendKeys("Livetech123@gmail.com");
		
//		WebElement password=driver.findElement(By.xpath("//input[@id='pass']"));
//		password.sendKeys("live123");
		
//		WebElement pass=driver.findElement(By.xpath("//*[@id=\"pass\"]"));
//		pass.sendKeys("Livetech123@gmail");
		
		//cssSelector
//		WebElement pass=driver.findElement(By.cssSelector("#pass"));
//		pass.sendKeys("Testing");
		
		WebElement pass=driver.findElement(By.cssSelector("input[id='pass']"));
	
		pass.sendKeys("Java");
		}

}
