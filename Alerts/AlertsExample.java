package com.Alerts;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertsExample {

	public static void main(String[] args) throws InterruptedException {

		System.setProperty("webdriver.chrome.driver", "C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\10 AM Batch\\CoreJavaPrograms\\BrowserDriverFiles\\chromedriver.exe");
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement alert=driver.findElement(By.id("alert1"));
		alert.click();
		Thread.sleep(3000);
		Alert alertMessage=driver.switchTo().alert();
		//alertMessage.accept();
		//alertMessage.dismiss();
		
		String text=alertMessage.getText();
		System.out.println(text);
		Thread.sleep(3000);
		//alertMessage.accept();
		
		//alertMessage.sendKeys("Livetech");
		
		
		
	}

}
