package page_pkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Reg_page 
{
	WebDriver driver;
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
	@FindBy(xpath="//*[@id=\"shopify-section-sections--20853758165182__header\"]/header/div[1]/div[3]/div/a[2]")WebElement profilebtn;
	@FindBy(xpath="//*[@id=\"root\"]/div/div/div[1]/img")WebElement popupclosebtn;
	@FindBy(xpath="//*[@id=\"headless-iframe-login\"]")WebElement frametag;
	@FindBy(xpath="//*[@id=\"customer_login\"]/a[2]")WebElement create_account;
	@FindBy(xpath="//*[@id=\"RegisterForm-FirstName\"]")WebElement first_name;
	@FindBy(xpath="//*[@id=\"RegisterForm-LastName\"]")WebElement last_name;
	@FindBy(xpath="//*[@id=\"RegisterForm-email\"]")WebElement email;
	@FindBy(xpath="//*[@id=\"RegisterForm-password\"]")WebElement password;
	@FindBy(xpath="//*[@id=\"create_customer\"]/a")WebElement signin_btn;
	//@FindBy()WebElement iframe2;
	@FindBy(css = "div > section > div > div.flex.w-full.items-center.p-4.pb-2.justify-between > button")WebElement closebtn_login_confirmation;
	
	public Reg_page(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void registration()
	{
		profilebtn.click();
		//wait.until(ExpectedConditions.visibilityOf(frametag));

		driver.switchTo().frame(frametag);
		wait.until(ExpectedConditions.visibilityOf(popupclosebtn));
		popupclosebtn.click();
		driver.switchTo().defaultContent();
		
		create_account.click();
		
		driver.switchTo().frame(frametag);
		wait.until(ExpectedConditions.visibilityOf(popupclosebtn));
		popupclosebtn.click();
		driver.switchTo().defaultContent();
			
	}
	
	public void registration_details()
	{
		first_name.sendKeys("Abccc");
		last_name.sendKeys("Dee");
		email.sendKeys("Abc@gmail.com");
		password.sendKeys("Abcde123.");
		signin_btn.click();
		
	}

//	public void go_to_login()
//	{
//		//driver.switchTo().frame(iframe2);
////		wait.until(ExpectedConditions.visibilityOf(closebtn_login_confirmation));	
////		closebtn_login_confirmation.click();
//		//driver.switchTo().defaultContent();
//		
//		signin_btn.click();
//	}
}
