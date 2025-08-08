package com.ContextClick;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClickExample {

	public static void main(String[] args) throws InterruptedException {

		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml5_ev_ondblclick3");
		driver.manage().window().maximize();
		driver.switchTo().frame("iframeResult");
		WebElement TextBox1=driver.findElement(By.id("field1"));
		TextBox1.clear();
		TextBox1.sendKeys("Livetech");
		
		WebElement field2=driver.findElement(By.id("field2"));
		
		WebElement CopyText=driver.findElement(By.xpath("/html/body/button"));
		Thread.sleep(3000);
		Actions action=new Actions(driver);
		action.moveToElement(CopyText).doubleClick().build().perform();
	
	}

}
