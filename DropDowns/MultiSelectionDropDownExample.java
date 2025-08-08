package com.DropDowns;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class MultiSelectionDropDownExample {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\10 AM Batch\\CoreJavaPrograms\\BrowserDriverFiles\\chromedriver.exe");
	ChromeDriver driver=new ChromeDriver();
	driver.get("https://www.hyrtutorials.com/p/html-dropdown-elements-practice.html");
	driver.manage().window().maximize();
	
	WebElement ide=driver.findElement(By.id("ide"));
	Select ideName=new Select(ide);
	List<WebElement>ideNameOptions=ideName.getOptions();
//	int options=courseNameOptions.size();
//	System.out.println(options);
	System.out.println(ideNameOptions.size());
	
	for(int i=0;i<ideNameOptions.size();i++)
	{
		System.out.println(ideNameOptions.get(i).getText());
	}
	System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@");
	
	for(WebElement options:ideNameOptions)
	{
		System.out.println(options.getText());
	}
	
	ideName.selectByIndex(0);
	Thread.sleep(3000);
	ideName.selectByVisibleText("IntelliJ IDEA");
	Thread.sleep(3000);
	ideName.selectByValue("nb");
	System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@");
	WebElement options=ideName.getFirstSelectedOption();
	System.out.println(options.getText());
	
	System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@@");
	
	List<WebElement>optionsCount=ideName.getAllSelectedOptions();
	
	for(WebElement optionsinSigle:optionsCount)
	{
		
		System.out.println(optionsinSigle.getText());
	}
	
	//ideName.deselectByIndex(0);
	//ideName.deselectByValue("nb");
	Thread.sleep(3000);
	ideName.deselectAll();
	
	}

}

