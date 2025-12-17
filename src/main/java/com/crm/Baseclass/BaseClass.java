package com.crm.Baseclass;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.crm.FileUtility.ReadFile;

@Test
public class BaseClass {
	 public static WebDriver driver=null;
	 
     @BeforeClass
     public static void preCondition() throws IOException {
     	String browser= ReadFile.propertiesFile("browser");
     	String url= ReadFile.propertiesFile("url");
     	
         if(browser.equalsIgnoreCase("Chrome")) {
     	  driver=new ChromeDriver();
     	 
         }
         else if(browser.equalsIgnoreCase("Edge")) {
         	 driver=new EdgeDriver();
         	 
         }
         else if (browser.equalsIgnoreCase("firefox")) {
         	 driver=new FirefoxDriver();
         }
         else {
         	 driver=new ChromeDriver();
         }
         
         driver.manage().window().maximize();
         
         driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
 
         driver.get(url);
         }
    
		
	@AfterClass
	public static void postCondition()
	{
	driver.close();	
	}
	

	
}
