package test_pkg;

import org.testng.annotations.Test;

import base_pkg.base_class;

public class Reg_test extends base_class
{
	@Test
	public void Reg_validation()
	{
		test=extent.createTest("Registration");
		Regobj.registration();
		Regobj.registration_details();
		//Regobj.go_to_login();
	}

}
