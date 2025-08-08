package com.AutoIT;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoITExample {

	public static void main(String[] args) throws IOException, InterruptedException {
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("http://127.0.0.1/orangehrm-4.2.0.1/symfony/web/index.php/auth/login");
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	driver.manage().timeouts().pageLoadTimeout(10,TimeUnit.SECONDS);
	
	WebElement userName=driver.findElement(By.id("txtUsername"));
	userName.sendKeys("JOSHI");
	
	WebElement password=driver.findElement(By.id("txtPassword"));
	password.sendKeys("Nandu@7899");
	
	driver.findElement(By.id("btnLogin")).click();
	
	WebElement pim=driver.findElement(By.id("menu_pim_viewPimModule"));
	pim.click();
	
	WebElement addEmploye=driver.findElement(By.id("menu_pim_addEmployee"));
	addEmploye.click();
	
	WebElement firstName=driver.findElement(By.id("firstName"));
	firstName.sendKeys("Lord");
	
	WebElement lastName=driver.findElement(By.id("lastName"));
	lastName.sendKeys("Balaji");
	
	WebElement photo=driver.findElement(By.id("photofile"));
	
	JavascriptExecutor js=(JavascriptExecutor)driver;
	
	js.executeScript("arguments[0].click();", photo);
	Thread.sleep(5000);
	Runtime.getRuntime().exec(System.getProperty("user.dir")+"//BrowserDriverFiles//FileUploadScript7.exe");
	Thread.sleep(5000);
	driver.findElement(By.id("btnSave")).click();
	Thread.sleep(5000);
	driver.findElement(By.id("btnSave")).click();
	Thread.sleep(5000);
	driver.findElement(By.id("empPic")).click();
	
	}

}
