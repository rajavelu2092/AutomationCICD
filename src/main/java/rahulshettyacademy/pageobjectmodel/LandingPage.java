package rahulshettyacademy.pageobjectmodel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.AbstractComponents.Abstractcomponent;

public class LandingPage extends Abstractcomponent {

	WebDriver driver;

	public LandingPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "userEmail")
	WebElement username;

	@FindBy(id = "userPassword")
	WebElement pass;

	@FindBy(id = "login")
	WebElement loginButton;
	
	@FindBy(id="toast-container")
	WebElement messagecard;

	public void navigatetoURL() {
		driver.get("https://rahulshettyacademy.com/client");
	}

	public ProductCatalog userLogin(String usernamevalue, String passwordvalue) {
		username.sendKeys(usernamevalue);
		pass.sendKeys(passwordvalue);
		loginButton.click();
		return new ProductCatalog(driver);
	}
	
	public String getErrorMessage() {
		waitforWebelementVisibility(messagecard);
		return messagecard.getText();
		 
	}

	
	
	
}
