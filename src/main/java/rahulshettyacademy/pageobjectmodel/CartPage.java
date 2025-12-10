package rahulshettyacademy.pageobjectmodel;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.AbstractComponents.Abstractcomponent;

public class CartPage extends Abstractcomponent  {
	WebDriver driver;

	public CartPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//div[@class='cartSection']/h3")
	List<WebElement> cartItems;
	
	@FindBy(xpath="//li/button[@class='btn btn-primary']")
	WebElement checkoutButton;
	
	
	public Boolean checkItem(String productName) {
	 Boolean flag= cartItems.stream().anyMatch(s->s.getText().equalsIgnoreCase(productName));
	return flag;
	}
	
	public Checkout gotocheckout() {
		checkoutButton.click();
		Checkout pay = new Checkout(driver);
		return pay;
	}
	

}
