package com.KeyboardActions;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyBoardExample {

	public static void main(String[] args) {
	ChromeDriver driver=new ChromeDriver();
	driver.get("https://demoqa.com/text-box");
	driver.manage().window().maximize();
	
	JavascriptExecutor js=(JavascriptExecutor)driver;
	js.executeScript("window.scrollBy(0,300)", " ");
	
	WebElement userName=driver.findElement(By.id("userName"));
	userName.sendKeys("Livetech");
	
	WebElement email=driver.findElement(By.id("userEmail"));
email.sendKeys("livetech123@gmail.com");

WebElement currentAddress=driver.findElement(By.id("currentAddress"));
currentAddress.sendKeys("livetech,Ameerpet");

Actions action=new Actions(driver);
action.keyDown(Keys.CONTROL);
action.sendKeys("a");
action.keyUp(Keys.CONTROL);
action.perform();

action.keyDown(Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL).perform();

WebElement permanentAddress=driver.findElement(By.id("permanentAddress"));

action.sendKeys(Keys.TAB);
action.perform();

action.keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform();


	}
	
	

}
