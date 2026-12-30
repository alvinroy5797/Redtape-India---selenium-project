package test_pkg;

import org.testng.annotations.Test;

import base_pkg.base_class;

public class Wishlist_test extends base_class
{
	@Test
	public void wishlist()
	{
		test=extent.createTest("Wishlist");
		wishlistobj.wishlist_validation();
	}

}
