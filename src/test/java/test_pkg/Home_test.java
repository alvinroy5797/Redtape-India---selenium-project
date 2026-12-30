package test_pkg;

import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import base_pkg.base_class;

public class Home_test extends base_class
{
	@Test(priority=1)
	public void going_to_home()
	{
		test=extent.createTest("To Home page");
		homeobj.go_to_home();
	}
	
	@Test(priority=2)
	public void taking_screenshot() throws Exception
	{
		test=extent.createTest("Taking Screenshots");
		homeobj.screenshots_mthd();
	}
	@Test(priority=3)
	public void scrolldown_refresh() throws Exception
	{
		test=extent.createTest("Scrolldown and refresh");
		homeobj.scrolldown_and_refresh();
		
	}
	
	
	

}
