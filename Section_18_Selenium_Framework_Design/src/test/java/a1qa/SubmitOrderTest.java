package a1qa;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import a1qa.TestComponents.BaseTest;
import a1qa.pageobjects.CartPage;
import a1qa.pageobjects.CheckoutPage;
import a1qa.pageobjects.ConfirmationPage;
import a1qa.pageobjects.LandingPage;
import a1qa.pageobjects.OrderPage;
import a1qa.pageobjects.ProductCatalogue;
import io.github.bonigarcia.wdm.WebDriverManager;

public class SubmitOrderTest extends BaseTest {

	String productName = "ZARA COAT 3";

	@Test
	public void submitOrder() throws IOException, InterruptedException {

		ProductCatalogue productcatalouge = landingpage.loginApplication("shahmayeed@gmail.com", "Admin1234!@");

		List<WebElement> products = productcatalouge.getProductList();
		productcatalouge.addProductToCart(productName);
		CartPage cartpage = productcatalouge.gotoCartPage();

		Boolean match = cartpage.verifyProductDisplay(productName);
		Assert.assertTrue(match);
		CheckoutPage checkoutpage = cartpage.goToCheckout();
		checkoutpage.selectCountry("ban", "Bangladesh");
		ConfirmationPage confirmationpage = checkoutpage.submitOrder();

		String confMessg = confirmationpage.getConfirmationMessage();
		Assert.assertTrue(confMessg.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
	}

	// to verify ZARa COAT 3 is displaying in orders page
	@Test(dependsOnMethods = { "submitOrder" })
	public void OrderHistoryTest() {

		ProductCatalogue productcatalouge = landingpage.loginApplication("shahmayeed@gmail.com", "Admin1234!@");
		OrderPage orderPage = productcatalouge.goToOrdersPage();
		Assert.assertTrue(orderPage.verifyOrderDisplay(productName));

	}

}
