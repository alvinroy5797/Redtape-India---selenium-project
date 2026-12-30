package page_pkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Login_page 
{
	WebDriver driver;
	WebDriverWait wait;
	@FindBy(xpath="//*[@id=\"shopify-section-sections--20853758165182__header\"]/header/div[1]/div[3]/div/a[2]")WebElement profilebtn;

	@FindBy(xpath="//*[@id=\"root\"]/div/div/div[1]/img")WebElement popupclosebtn;
	@FindBy(xpath="//*[@id=\"headless-iframe-login\"]")WebElement iframetag;
	@FindBy(xpath="//*[@id=\"CustomerEmail\"]")WebElement emailfield;
	@FindBy(xpath="//*[@id=\"CustomerPassword\"]")WebElement passwordfield;
	@FindBy(xpath="//*[@id=\"customer_login\"]/button")WebElement submitbtn2;
	
	public Login_page(WebDriver driver)
	{
		this.driver=driver;
		wait=new WebDriverWait(driver,Duration.ofSeconds(4));
		PageFactory.initElements(driver, this);
	}
	
	public void popup_handling()
	{
		profilebtn.click();
		wait.until(ExpectedConditions.visibilityOf(iframetag));
		driver.switchTo().frame(iframetag);
		wait.until(ExpectedConditions.visibilityOf(popupclosebtn));
		popupclosebtn.click();
		driver.switchTo().defaultContent();
	}
	
	public void login_details(String email , String password)
	{
		 emailfield.sendKeys(email);
		 passwordfield.sendKeys(password);
		 submitbtn2.click();	 
	}
	
	public void url_verification()
	{
        boolean urlresult=wait.until(ExpectedConditions.urlContains("https://redtape.com/account?analytics_trace_id"));
        if(urlresult)
        {
        	System.out.println("Login successfull");
        }
        
	}
	
	
	
}
