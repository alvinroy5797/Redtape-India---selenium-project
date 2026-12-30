package page_pkg;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Search_page 
{
	WebDriver driver;
	WebDriverWait wait;
	Actions act;
	
	@FindBy(xpath="//*[@id=\"SearchInput-sections--20853758165182__header\"]")WebElement search;
	@FindBy(xpath="//*[@id=\"SortBy-search\"]")WebElement sort_by;
	@FindBy(xpath="//*[@id=\"ProductsList\"]/div[1]/div/div/div[1]/a/motion-element")WebElement shirt_image;
	@FindBy(xpath="//div[@id='ProductsList']//div[1]//div[1]//div[1]//div[1]//div[2]//button[1]//div[1]//span[2]")WebElement choose_options_btn;
	@FindBy(xpath="//span[normalize-space()='View full details']")WebElement view_details;
//	@FindBy(xpath="")WebElement ;
	
	
	public Search_page(WebDriver driver)
	{
		this.driver=driver;
		wait=new WebDriverWait(driver,Duration.ofSeconds(3));
		act=new Actions(driver);
		PageFactory.initElements(driver, this);
	}
	
	public void search_and_sorting() throws Exception
	{
		search.sendKeys("shirts");
		
		act.sendKeys(Keys.ENTER).perform();
	
		Select obj=new Select(sort_by);
		
		obj.selectByIndex(1);
		Thread.sleep(2000);
		obj.selectByValue("price-descending");
		Thread.sleep(2000);
		obj.selectByVisibleText("Relevance");
		Thread.sleep(2000);

		
	}
	
	public void popup_handling()
	{
		wait.until(ExpectedConditions.visibilityOf(shirt_image));
		act.moveToElement(shirt_image).perform();
		wait.until(ExpectedConditions.visibilityOf(choose_options_btn)).click();
		wait.until(ExpectedConditions.visibilityOf(view_details)).click();
		
		
	}
	

}
