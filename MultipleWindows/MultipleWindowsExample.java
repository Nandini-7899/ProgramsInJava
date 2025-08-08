package com.MultipleWindows;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleWindowsExample {

	public static void main(String[] args) {
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("http://www.gmail.com");
		driver.manage().window().maximize();
		
		String Parentwindow=driver.getWindowHandle();
		System.out.println(Parentwindow);
		
		WebElement help=driver.findElement(By.linkText("Help"));
		help.click();
		String Parentwindow1=driver.getWindowHandle();
		System.out.println(Parentwindow1);
		
		System.out.println(driver.getTitle());
		
		
		Set<String>childWindow=driver.getWindowHandles();
		System.out.println(childWindow);
		
		
		//1 Approach:
		//converting set into list object.
//		List<String>WindowList=new ArrayList<>(childWindow);
//		
//		String window1=WindowList.get(0);
//		String window2=WindowList.get(1);
//		System.out.println(driver.getTitle());
//		driver.switchTo().window(window2);
//		System.out.println(driver.getTitle());
		
		//2nd Approach
		
		for(String windowID:childWindow)
		{
			
			driver.switchTo().window(windowID);
			System.out.println(driver.getTitle());
			
			//if(driver.getTitle().equals("Gmail"))
				driver.close();
			
		}
	}

}
