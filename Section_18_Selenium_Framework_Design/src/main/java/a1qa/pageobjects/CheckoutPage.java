package a1qa.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import a1qa.AbstractComponents.AbstractComponent;

public class CheckoutPage extends AbstractComponent {

	WebDriver driver;

	public CheckoutPage(WebDriver driver) {
		// initialization
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(css = "input[placeholder='Select Country']")
	WebElement country;

	@FindBy(css = " .action__submit")
	WebElement submit;

	@FindBy(css = ".list-group-item span")
	List<WebElement> selectCountry;

	public void selectCountry(String partialName, String countryName) throws InterruptedException {

		scrollPage();
		country.sendKeys(partialName);
		Thread.sleep(3000);

		List<WebElement> options = selectCountry;

		for (WebElement option : options) {
			if (option.getText().equalsIgnoreCase(countryName)) {
				option.click();
				break;
			}
		}

	}

	public ConfirmationPage submitOrder() {
		submit.click();
		return new ConfirmationPage(driver);
		 
	}

	 
}
