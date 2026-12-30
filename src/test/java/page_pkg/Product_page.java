package page_pkg;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class Product_page 
{
	WebDriver driver;
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));

	
	@FindBy(xpath="//*[@id=\"variant-selects-template--20853766521022__main\"]/fieldset[1]/label[4]")WebElement select_size_btn;
	@FindBy(xpath="//*[@id=\"ProductSubmitButton-template--20853766521022__main\"]/span")WebElement add_to_cart_btn;
	@FindBy(xpath="//*[@id=\"shopify-block-AWjY5NlN3b1RZTkpYc__se_wishlist_engine_product_page_MKnyRg\"]/div/div")WebElement add_to_wishlist_btn;
	@FindBy(xpath="//*[@id=\"ProductInfo-template--20853766521022__main\"]/div/div[8]/div/a[1]")WebElement facebook_btn;
	
		public Product_page(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
		
	public void window_handling() throws Exception	
	{
		String redtape=driver.getWindowHandle();
		System.out.println("Title : "+driver.getTitle());
		

		Set<String> handles = driver.getWindowHandles();

		String facebook = "";

		for(String handle : handles)
		{
		    if(!handle.equals(redtape))
		    {
		        facebook = handle;
		    }
		    
		}
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("scrollBy(0,500)");
		
		wait.until(ExpectedConditions.visibilityOf(facebook_btn)).click();
		driver.switchTo().window(facebook);
		Thread.sleep(2000);
		driver.close();
		driver.switchTo().window(redtape);
	
	}
	public void add_to_cart() 
	{
		
		
		add_to_wishlist_btn.click();
		
		select_size_btn.click();
		add_to_cart_btn.click();
	
		
	}

}
