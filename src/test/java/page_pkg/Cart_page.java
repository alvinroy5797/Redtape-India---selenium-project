package page_pkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Cart_page 
{
	WebDriver driver;
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(3));
	
	@FindBy(xpath="/html/body/div[4]/cart-drawer/div[2]/div/div[4]/div[2]/div/form/a/span")WebElement view_cart;
	@FindBy(xpath="//*[@id=\"MainCart-template--20853765537982__main-cart\"]/div[2]/div/div[3]/div[2]/div/button")WebElement buy_now_btn;
	@FindBy(xpath="//*[@id=\"CartDrawer-sections--20853759541438__cart-drawer\"]/div[1]/div/button")WebElement cart_popup_close;
	@FindBy(xpath="/html/body/div[4]/cart-drawer/div[2]/div/div[3]/div[3]/cart-items/ul/li/div/div/div[2]/div[1]/quantity-input/button[1]")WebElement minus_btn;
//	@FindBy(xpath="")WebElement ;
//	@FindBy(xpath="")WebElement ;
//	@FindBy(xpath="")WebElement ;
	public Cart_page(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void cart_popup() throws Exception
	{
		wait.until(ExpectedConditions.visibilityOf(view_cart)).click();
		
		wait.until(ExpectedConditions.visibilityOf(buy_now_btn)).click();
		
		Thread.sleep(2000);	
		driver.navigate().back();
		wait.until(ExpectedConditions.visibilityOf(minus_btn)).click();
		Thread.sleep(2000);
		wait.until(ExpectedConditions.visibilityOf(cart_popup_close)).click();
		
	}

}
