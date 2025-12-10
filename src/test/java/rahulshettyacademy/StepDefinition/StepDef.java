package rahulshettyacademy.StepDefinition;

import java.io.IOException;

import org.testng.Assert;
import org.testng.AssertJUnit;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageobjectmodel.CartPage;
import rahulshettyacademy.pageobjectmodel.Checkout;
import rahulshettyacademy.pageobjectmodel.LandingPage;
import rahulshettyacademy.pageobjectmodel.ProductCatalog;
import rahulshettyacademy.pageobjectmodel.SuccessPage;


public class StepDef extends BaseTest {
	public LandingPage login;
	public ProductCatalog loadItems;
	public SuccessPage success;
	
	
	@Given("Navigate to the landing page")
	public void navigate_to_the_landing_page() throws IOException {
		login= launchApplication();
	}
	
	@Given("^Login with username (.+) and password (.+)$")
	public void Login_with_username_and_password(String username, String password) {
		 loadItems = login.userLogin(username, password);

	}
	
	@When("^add the product(.+) to the card$")
	public void add_the_product_to_the_card(String productName) {
		loadItems.waitforProduct();
		loadItems.filterProduct(productName);
		loadItems.addtoCart(productName);
		
	}
	
	@When("^Checkout the product(.+) from the cart$")
	public void Checkout_the_product_from_the_cart(String productName) {
		loadItems.waitforcarticon();
		CartPage checkProd = loadItems.clickCarticon();
		Boolean flag = checkProd.checkItem(productName);
		Assert.assertTrue(flag);
		Checkout pay = checkProd.gotocheckout();
		success= pay.checkout("987", "Rajavelu", "Ind");
		
	}
	
	@Then("{string} message is displayed on the confirmation page.")
	public void message_is_displayed_on_the_confirmation_page(String mess) {
		String text= success.verifysuccessText();
		Assert.assertEquals(text, mess);
	}

} 
