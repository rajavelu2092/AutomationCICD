package rahulshettyacademy.pageobjectmodel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.AbstractComponents.Abstractcomponent;

public class SuccessPage extends Abstractcomponent {
	WebDriver driver;

	public SuccessPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(xpath = "//h1")
	WebElement successText;

	@FindBy(xpath = "//label[@class='ng-star-inserted']")
	WebElement orderID;
	
	@FindBy(xpath = "(//button[@class='btn btn-custom'])[2]")
	WebElement orderMenu;

	public String verifysuccessText() {
		return successText.getText();
	}


}
