package com.crm.Listners;

import java.io.ObjectInputFilter.Status;
import java.time.LocalDate;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.crm.Baseclass.BaseClass;

public class ExtentReport extends BaseClass implements ITestListener {
	  public static ExtentSparkReporter spark=null;
	  public static ExtentReports report=null;
	  public static ExtentTest test=null;
	  
		@Override
		public void onTestStart(ITestResult result) {
			String name = result.getMethod().getMethodName();
			//Reporter.log(name+"is onTestStart",true);
			test=report.createTest(name);
		}
	   
		@Override
		public void onTestSuccess(ITestResult result) {
			String name = result.getMethod().getMethodName();
			 
		 test.log(Status.PASS, name+"is pass");
		}

		@Override
		public void onTestFailure(ITestResult result) {
			String name = result.getMethod().getMethodName();
	 
		 
//			try {
//				Thread.sleep(5000);
//			} catch (InterruptedException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
			Reporter.log("onTestFailure",true);
			String date = LocalDate.now().toString().replace(':', '-');
			String DynamicName = date+name;
			try {
				 Thread.sleep(2000);
			}
			catch(InterruptedException e) {
				 e.printStackTrace();
			}
			
			Reporter.log(name+"is on test failure",true);
			
		 TakesScreenshot ts=(TakesScreenshot)driver;
//			File from = ts.getScreenshotAs(OutputType.FILE);
		 String  from = ts.getScreenshotAs(OutputType.BASE64);
//			File to = new File(".\\src\\test\\resources\\OrangeHRM"+DynamicName+".png");
	        test.addScreenCaptureFromBase64String(from);
			
			
//			try {
//				FileHandler.copy(from, to);
//			} catch (IOException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
		}
		
		@Override
		public void onTestSkipped(ITestResult result) {
			// TODO Auto-generated method stub
			//ITestListener.super.onTestSkipped(result);
			String name = result.getMethod().getMethodName();
			Reporter.log(name+"is onTestStart",true);
			 test.log(Status.SKIP, name+"is skipped");
		}

		
		public void onStart(ITestResult context) {
			// TODO Auto-generated method stub
			//ITestListener.super.onStart(context);
			//String name = result.getMethod().getMethodName();
			//Reporter.log(name+"is onTestStart",true);
			 Reporter.log("onStart",true);
			 spark =new ExtentSparkReporter (".\\src\\test\\resources\\OrangeHRM\\HRMReport.html");
			 
			 //configure
			 spark.config().setDocumentTitle("Orangehtrm");
			 spark.config().setReportName("mani");
			 spark.config().setTheme(Theme.DARK);
			 
			 report=new ExtentReports();
			 //ExtentReport
			 report.setSystemInfo("System Brand","Hp");
			 report.setSystemInfo("os","windoews");
			 report.setSystemInfo("browser","Chrome11");
			 // attach Spark to report
			 report.attachReporter(spark);
			 
			
		}
		

		@Override
		public void onFinish(ITestContext context) {
			 	Reporter.log("onFinish",true);
			report.flush();
		}
		
		
		
		 
		
}
