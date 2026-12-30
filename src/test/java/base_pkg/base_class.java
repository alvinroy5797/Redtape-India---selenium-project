package base_pkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import page_pkg.Cart_page;
import page_pkg.Home_page;
import page_pkg.Login_page;
import page_pkg.Product_page;
import page_pkg.Search_page;
import page_pkg.Wishlist_page;
import page_pkg.Reg_page;

public class base_class {
	public static WebDriver driver;
	public Reg_page Regobj;
	public Login_page loginobj;
	public Home_page homeobj;
	public Product_page productobj;
	public Search_page searchobj;
	public Cart_page cartobj;
	public Wishlist_page wishlistobj;
	
	public static ExtentSparkReporter reporter;
	public static ExtentReports extent;
	public static ExtentTest test;
	
	
	
	
	@BeforeTest
	public void browser_setup()
	{
		reporter = new ExtentSparkReporter("./Reports/myreport1.html"); 
		reporter.config().setDocumentTitle("Redtape automation report");
		reporter.config().setReportName("functional test");
		reporter.config().setTheme (Theme.DARK);
		
		extent = new ExtentReports();
		extent.attachReporter(reporter);
		
		extent.setSystemInfo("Hostname", "localhost");
		extent.setSystemInfo("OS", "windows10");
		extent.setSystemInfo("Tester Name", "Alvin Roy");
		extent.setSystemInfo("Browser Name", "Google Chrome");
		
		driver= new ChromeDriver();
		driver.get("https://redtape.com/");
		driver.manage().window().maximize();
		
	}
	
	@BeforeMethod
	public void mthds() 
	{
		Regobj= new Reg_page(driver);
		loginobj=new Login_page(driver);
		homeobj=new Home_page(driver);
		searchobj=new Search_page(driver);
		productobj=new Product_page(driver);
		cartobj=new Cart_page(driver);
		wishlistobj=new Wishlist_page(driver);
	}
	
	@AfterMethod
	public void aftmthd(ITestResult result) throws Exception {

	    if (result.getStatus() == ITestResult.FAILURE) {

	        test.log(Status.FAIL, "test case failed is " + result.getName());
	        test.log(Status.FAIL, "test case failed is " + result.getThrowable());

	    }

	    else if (result.getStatus() == ITestResult.SUCCESS) {
	        test.pass("Test Passed: " + result.getName());

	    }

	    else if (result.getStatus() == ITestResult.SKIP) {
	        test.skip("Test Skipped: " + result.getName());
	    }
	}

	@AfterTest
	public void endReport() {
	    extent.flush();
	    driver.quit();
	}

}
