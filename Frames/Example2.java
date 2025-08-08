package com.Frames;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Example2 {

	public static void main(String[] args) {
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://ui.vision/demo/webtest/dragdrop/");
		driver.manage().window().maximize();
		
		WebElement first=driver.findElement(By.id("one"));
		
		WebElement second=driver.findElement(By.id("two"));

		WebElement third=driver.findElement(By.id("three"));

		WebElement Fourth=driver.findElement(By.id("four"));

		WebElement five=driver.findElement(By.id("five"));
		
		WebElement target=driver.findElement(By.id("bin"));
		Actions action=new Actions(driver);
		action.dragAndDrop(first, target).build().perform();
		action.dragAndDrop(second, target).build().perform();
		action.dragAndDrop(Fourth, target).build().perform();
		action.dragAndDrop(third, target).build().perform();
		action.dragAndDrop(five, target).build().perform();
	}

}
