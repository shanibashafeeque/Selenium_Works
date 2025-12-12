package test_package;

import java.io.IOException;

import org.testng.annotations.Test;

import base_package.Base_class;

public class Cart_page_test extends Base_class {

	@Test(priority = 1)

	public void setvalues() {

		obj.login("standard_user", "secret_sauce");
		obj1.addtocart();
		obj1.ckeckOut();
		obj2.form("Mohan", "Kumar", "12345");

	}

	@Test(priority = 2)

	public void Screenshot() throws IOException {
		obj2.screenshot();

	}

}
