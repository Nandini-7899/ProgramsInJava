package com.RadioButtons;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RadioButtonsExample {

	public static void main(String[] args) throws InterruptedException {
		//System.setProperty("webdriver.chrome.driver", "C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\10 AM Batch\\CoreJavaPrograms\\BrowserDriverFiles\\chromedriver.exe");
	ChromeDriver driver=new ChromeDriver();
	driver.get("https://echoecho.com/htmlforms10.htm");
	JavascriptExecutor js=(JavascriptExecutor)driver;
	js.executeScript("window.scrollBy(0,1000)", " ");
	driver.manage().window().maximize();
	WebElement tableProperty=driver.findElement(By.xpath("/html/body/div[2]/table[9]/tbody/tr/td[4]/table/tbody/tr/td/div/span/form/table[3]/tbody/tr/td/table/tbody/tr/td"));
	List<WebElement>grop1Elements=tableProperty.findElements(By.name("group1"));
//	int links=grop1Elements.size();
//	System.out.println(links);
	System.out.println(grop1Elements.size());
	
	for(int i=0;i<grop1Elements.size();i++)
	{
		grop1Elements.get(i).click();
		Thread.sleep(5000);
	for(int j=0;j<grop1Elements.size();j++)
	{
	String elements=grop1Elements.get(j).getAttribute("value")+"   "+grop1Elements.get(j).getAttribute("checked");
	System.out.println(elements);
	}
	}
	
	}

}
