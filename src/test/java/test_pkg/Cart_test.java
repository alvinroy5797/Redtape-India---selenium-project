package test_pkg;

import org.testng.annotations.Test;

import base_pkg.base_class;

public class Cart_test extends base_class
{

	@Test
	public void cart_popup_handling() throws Exception
	{
		test=extent.createTest("Cart page");
		cartobj.cart_popup();
	}
}
