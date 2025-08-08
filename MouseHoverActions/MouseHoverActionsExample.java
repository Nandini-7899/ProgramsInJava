package com.MouseHoverActions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHoverActionsExample {

	public static void main(String[] args) throws InterruptedException {

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\10 AM Batch\\CoreJavaPrograms\\BrowserDriverFiles\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.urbanladder.com/");
		driver.manage().window().maximize();
		
	WebElement Collection=	driver.findElement(By.xpath("/html/body/div[1]/header/div[2]/div/nav/div/ul/li[1]/span"));

	Actions action=new Actions(driver);
	action.moveToElement(Collection).build().perform();
	Thread.sleep(5000);
	WebElement Explore=driver.findElement(By.xpath("/html/body/div[1]/header/div[2]/div/nav/div/ul/li[1]/div/div/ul/li[1]/ul/li[1]/a/span"));
	Explore.click();
	Thread.sleep(5000);
	driver.navigate().back();
	WebElement Collection1=	driver.findElement(By.xpath("/html/body/div[1]/header/div[2]/div/nav/div/ul/li[1]/span"));
	Actions action1=new Actions(driver);
	action1.moveToElement(Collection1).build().perform();
	Thread.sleep(5000);
	WebElement living=driver.findElement(By.xpath("/html/body/div[1]/header/div[2]/div/nav/div/ul/li[1]/div/div/ul/li[1]/ul/li[4]/a/span"));
	living.click();
	}

}
