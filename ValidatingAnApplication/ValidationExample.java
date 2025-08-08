package com.ValidatingAnApplication;

import org.openqa.selenium.chrome.ChromeDriver;

public class ValidationExample {

	public static void main(String[] args) {
System.setProperty("webdriver.chrome.driver", "C:\\Users\\M RAMA CHENNAREDDY\\Desktop\\10 AM Batch\\CoreJavaPrograms\\BrowserDriverFiles\\chromedriver.exe");
ChromeDriver driver=new ChromeDriver();
driver.get("http://127.0.0.1/orangehrm-4.2.0.1/symfony/web/index.php/auth/login");
driver.manage().window().maximize();

String Expected_Title="Orange";
System.out.println(Expected_Title);
String Actual_Title=driver.getTitle();
System.out.println(Actual_Title);

if(Expected_Title.equals(Actual_Title))
{
	System.out.println("pass");
}
else
{
	System.out.println("fail");
}
if(Expected_Title.equalsIgnoreCase(Actual_Title))
{
	System.out.println("pass");
}
else
{
	System.out.println("fail");
}
if(Actual_Title.contains(Expected_Title))
{
	System.out.println("pass");
}
else
{
	System.out.println("fail");
}

	}

}
