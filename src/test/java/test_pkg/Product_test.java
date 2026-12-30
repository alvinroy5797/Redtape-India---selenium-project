package test_pkg;

import org.testng.annotations.Test;

import base_pkg.base_class;

public class Product_test extends base_class
{
	@Test(priority=1)
	public void window() throws Exception 
	{
		test=extent.createTest("Facebook Window handling");
		productobj.window_handling();
		
		
	}
	@Test(priority=2)
	public void addtocart()
	{
		test=extent.createTest("Add to cart");
		productobj.add_to_cart();
	}
}
