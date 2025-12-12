package test_package;

import org.testng.annotations.Test;

import base_package.Base_class;

public class Swag_login_test extends Base_class {

	// WebDriver driver;

	@Test(priority = 1)

	public void loginvalidation() {

		obj.login("standard_user", "secret_sauce");

	}

	@Test(priority = 2)
	public void login_check() {

		String expecturl = "https://www.saucedemo.com/inventory.html"; // home page url
		String actualurl = obj.url_validation();

		if (expecturl.equals(actualurl)) {
			System.out.println("Login pass");

		} else {
			System.out.println("Login fail");
		}

	}

}
