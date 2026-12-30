package page_pkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Wishlist_page 
{
	WebDriver driver;
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(3));
	//css="a[class='header__icon h-wishlist-icon wishlist-page-widget'] svg path"
	@FindBy(xpath="//*[@id=\"shopify-section-sections--20853758165182__header\"]/header/div[1]/div[4]/div/a[4]")WebElement wishlist_icon;
	@FindBy(xpath="//*[@id=\"wishlist_select_all\"]")WebElement checkbox;
	@FindBy(xpath="/html/body/div[9]/div/div[2]/div[3]/div/div/div[2]/button")WebElement move_to_cart;
	@FindBy(xpath="//*[@id=\"sewp-engine-popupinr\"]/div[1]/div[2]/button")WebElement wishlist_close;
	
	public Wishlist_page(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void wishlist_validation()
	{
		wait.until(ExpectedConditions.visibilityOf(wishlist_icon)).click();
		checkbox.click();
		wait.until(ExpectedConditions.visibilityOf(move_to_cart)).click();
		wait.until(ExpectedConditions.visibilityOf(wishlist_close)).click();
	}

}
