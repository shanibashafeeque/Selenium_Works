package page_package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

public class Home_Page {

	WebDriver driver;

	@FindBy(xpath = "//*[@id=\"header_container\"]/div[2]/div/span/select")
	WebElement dropdown;
	@FindBy(xpath = "//*[@id=\"header_container\"]/div[2]/div/span/select/option[1]")
	WebElement atoz;
	@FindBy(xpath = "//*[@id=\"add-to-cart-test.allthethings()-t-shirt-(red)\"]")
	WebElement add;
	@FindBy(xpath = "//*[@id=\"shopping_cart_container\"]/a")
	WebElement carticon;
	@FindBy(xpath = "//*[@id=\"checkout\"]")
	WebElement checkout;

	public Home_Page(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@Test(priority = 1)
	public void drop() {
		dropdown.click();
		atoz.click();

	}

	@Test(priority = 2)
	public void addtocart() {

		add.click();
		carticon.click();
	}

	@Test(priority = 3)

	public void carticon() {
		carticon.click();
	}

	@Test(priority = 4)
	public void ckeckOut() {
		checkout.click();
	}

	@Test
	public String title() {
		return driver.getTitle();

	}

}
