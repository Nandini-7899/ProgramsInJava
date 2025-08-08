package com.DropDowns;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SingleSelectionDropdownExample {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\10 AM Batch\\CoreJavaPrograms\\BrowserDriverFiles\\chromedriver.exe");
	ChromeDriver driver=new ChromeDriver();
	driver.get("https://www.hyrtutorials.com/p/html-dropdown-elements-practice.html");
	driver.manage().window().maximize();
	
	WebElement course=driver.findElement(By.id("course"));
	Select courseName=new Select(course);
	List<WebElement>courseNameOptions=courseName.getOptions();
//	int options=courseNameOptions.size();
//	System.out.println(options);
	System.out.println(courseNameOptions.size());
	
	for(int i=0;i<courseNameOptions.size();i++)
	{
		System.out.println(courseNameOptions.get(i).getText());
	}
	System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@");
	
	for(WebElement options:courseNameOptions)
	{
		System.out.println(options.getText());
	}
	
	courseName.selectByIndex(1);
	Thread.sleep(3000);
	courseName.selectByVisibleText("Dot Net");
	Thread.sleep(3000);
	courseName.selectByValue("js");
	System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@");
	WebElement options=courseName.getFirstSelectedOption();
	System.out.println(options.getText());
	
	System.out.println("@@@@@@@@@@@@@@@@@@@@@@@@@@@@");
	
	List<WebElement>optionsCount=courseName.getAllSelectedOptions();
	
	for(WebElement optionsinSigle:optionsCount)
	{
		
		System.out.println(optionsinSigle.getText());
	}
	
//	courseName.deselectByIndex(1);
	//courseName.deselectByValue("js");
	
	}

}

