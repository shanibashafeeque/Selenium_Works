package test_package;

import org.testng.annotations.Test;

import base_package.Base_class;

//extend base class
public class Home_Page_test extends Base_class {

	@Test(priority = 1)

	public void title_validation() {

		String expect = "Swaglab";
		String actual = obj1.title();
		if (expect.equals(actual)) {
			System.out.println("Pass");
		} else {
			System.out.println("Fail");
		}
	}

	@Test(priority = 2)
	public void dropdowntest() {

		obj.login("standard_user", "secret_sauce");
		obj1.drop();
	}

	@Test(priority = 3)
	public void addtocart_test() {
		obj1.addtocart();
		obj1.carticon();

	}

	@Test(priority = 4)
	public void checkout_test() {
		obj1.ckeckOut();
	}

}
