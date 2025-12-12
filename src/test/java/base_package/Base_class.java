package base_package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import page_package.Cart_page;
import page_package.Home_Page;
import page_package.Swag_login;

public class Base_class {
	public static WebDriver driver;
	public Swag_login obj;
	public Home_Page obj1;
	public Cart_page obj2;

	@BeforeClass

	public void setup() {

		ChromeOptions options = new ChromeOptions();
		options.addArguments("--incognito");

		driver = new ChromeDriver(options);
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();

	}

	@BeforeMethod

	public void objmethod() {
		obj = new Swag_login(driver); // can be used in every @test method in the test class(Swaglogintest)
		obj1 = new Home_Page(driver);
		obj2 = new Cart_page(driver);

	}

}
