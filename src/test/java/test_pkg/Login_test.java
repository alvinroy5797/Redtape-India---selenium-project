package test_pkg;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base_pkg.base_class;
import page_pkg.Login_page;
import utils.Excelutils;

public class Login_test extends base_class
{
	@Test(priority=1)
	public void popup_close()
	{
		test=extent.createTest("Login popup handling");
		loginobj.popup_handling();
		
	}

	@DataProvider(name = "loginData")
    public Object[][] getData() throws Exception
    {
		
        String path = "C:\\Users\\nexus\\OneDrive\\Desktop\\Selelenium works\\redtape.xlsx";
        String sheet = "login";

        return Excelutils.getTestData(path, sheet);
    }

    @Test(dataProvider = "loginData",priority=2)
    public void login_validation(String email, String password)
    {
    	test=extent.createTest("Login validation");
        loginobj.login_details(email, password);

        System.out.println("Executed for -- " + email);
        

        
    }
    @Test(priority=3)
	public void url_validation()
	{
    	test=extent.createTest("Login validation");
		loginobj.url_verification();
		
	}
}
