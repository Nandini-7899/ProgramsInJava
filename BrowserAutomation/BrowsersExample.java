package com.BrowserAutomation;

import org.openqa.selenium.chrome.ChromeDriver;

public class BrowsersExample {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\10 AM Batch\\CoreJavaPrograms\\BrowserDriverFiles\\chromedriver.exe");
        ChromeDriver driver=new ChromeDriver();
        driver.get("https://www.facebook.com/");
        //Thread.sleep(5000);
        driver.manage().window().maximize();
        
//       String title= driver.getTitle();
//       System.out.println(title);
       
         System.out.println(driver.getTitle());
	
//	    String url= driver.getCurrentUrl();
//	    System.out.println(url);
	    
         System.out.println(driver.getCurrentUrl());
         
       String sourceCode= driver.getPageSource();
       System.out.println(sourceCode);
       Thread.sleep(5000);
       
       driver.navigate().to("https://www.flipkart.com/");
       Thread.sleep(5000);
       driver.navigate().back();
       Thread.sleep(5000);
       driver.navigate().forward();
       Thread.sleep(5000);
       driver.navigate().refresh();
       
      // driver.close();
       
       driver.quit();
       
       
	
	}

}
