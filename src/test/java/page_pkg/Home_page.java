package page_pkg;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Home_page 
{
	WebDriver driver;
	WebDriverWait wait;
	
	@FindBy(xpath="//*[@id=\"shopify-section-sections--20853758165182__header\"]/header/div[1]/div[2]/a/img[2]")WebElement redtape_account_logo;
	@FindBy(xpath="//*[@id=\"shopify-section-sections--20853758165182__header\"]/header/div[1]/h1/a/img[2]")WebElement redtape_home_logo;
	
//	@FindBy(xpath="")WebElement ;
//	@FindBy(xpath="")WebElement ;
	
	
	public Home_page(WebDriver driver)
	{
		this.driver=driver;
		wait=new WebDriverWait(driver,Duration.ofSeconds(3));
		PageFactory.initElements(driver, this);
	}
	
	public void go_to_home()
	{
		redtape_account_logo.click();
	}
	
	public void screenshots_mthd() throws Exception
	{
		Thread.sleep(2000);
		File s = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s,new File("C:\\Users\\nexus\\OneDrive\\Desktop\\Redtape\\screenshot\\home_screenshot.png"));
		
		File logoscnshot =redtape_home_logo.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(logoscnshot,new File("C:\\Users\\nexus\\OneDrive\\Desktop\\Redtape\\screenshot\\logo_screenshot.png"));
	}
	
	public void scrolldown_and_refresh() throws Exception
	{
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("scrollBy(0,1000)");
		
		Thread.sleep(2000);

		driver.navigate().refresh();

		
	}
	
	
	
	

}
