package utility;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;

public class ReportGenerator {	
		
		public static ExtentReports extent;
	    public static ExtentTest test;
	   
	@BeforeSuite
	public static void beforeSuite() 
	{
		  extent = new ExtentReports ("", true);
	}

	@AfterSuite
	public static void afterSuite() 
	{
		 extent.flush();
		 extent.close();
	}


	}
