package test_pkg;

import org.testng.annotations.Test;

import base_pkg.base_class;

public class Search_test extends base_class
{
	@Test(priority=1)
	public void performing_search_and_sorting() throws Exception
	{
		test=extent.createTest("Searching and sorting");
		searchobj.search_and_sorting();				
	}
	@Test(priority=2)
	public void popuphandling()
	{
		test=extent.createTest("Product popup handling");
		searchobj.popup_handling();
	}

}
