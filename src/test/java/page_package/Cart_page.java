package page_package;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Cart_page {
	WebDriver driver;

	@FindBy(xpath = "//*[@id=\"first-name\"]")
	WebElement FirstName;
	@FindBy(xpath = "//*[@id=\"last-name\"]")
	WebElement LastName;
	@FindBy(xpath = "//*[@id=\"postal-code\"]")
	WebElement PostalCode;
	@FindBy(xpath = "//*[@id=\"continue\"]")
	WebElement Continue;
	@FindBy(xpath = "//*[@id=\"finish\"]")
	WebElement Finish;

	public Cart_page(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	public void form(String first_name, String last_name, String Postal_Code) {

		FirstName.sendKeys(first_name);
		LastName.sendKeys(last_name);
		PostalCode.sendKeys(Postal_Code);
		Continue.click();
		Finish.click();

	}

	public void screenshot() throws IOException {
		File s = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(s, new File("C:\\Users\\USER\\Desktop\\Selenium Works\\Screenshot\\Thank_You.png"));
		System.out.println("Screenshot Successfully Saved");
	}
}

