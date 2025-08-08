package com.Scrolldowns;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver.Window;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrolldownsExample {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		JavascriptExecutor js=(JavascriptExecutor)driver;
		//js.executeScript("window.scrollBy(0,500)", " ");
		//Thread.sleep(3000);
		//js.executeScript("window.scrollBy(0,-500)", " ");
		
		//Scenario 2
		WebElement entry=driver.findElement(By.linkText("Entry Ad"));
		
		js.executeScript("arguments[0].scrollIntoView();", entry);
		
		//Scenario 3
		
		//js.executeScript("window.scrollTo(0,document.body.scrollHeight)");

	}

}
