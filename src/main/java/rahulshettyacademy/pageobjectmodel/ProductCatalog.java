package rahulshettyacademy.pageobjectmodel;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import rahulshettyacademy.AbstractComponents.Abstractcomponent;

public class ProductCatalog extends Abstractcomponent {

	WebDriver driver;

	public ProductCatalog(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(className = "mb-3")
	List<WebElement> items;
	By productList = By.className("mb-3");
	By addtoCart = By.cssSelector("button[class='btn w-10 rounded']");
	By toastmessage = By.id("toast-container");

	public List<WebElement> waitforProduct() {
		waitforWebelementsVisibility(items);
		return items;

	}

	public WebElement filterProduct(String prod) {
		WebElement pro = waitforProduct().stream()
				.filter(s -> s.findElement(By.cssSelector("div h5 b")).getText().equals(prod)).findFirst().orElse(null);
		return pro;
	}

	public void addtoCart(String prod) {
		WebElement produc = filterProduct(prod);
		waitforClickable(addtoCart);
		produc.findElement(addtoCart).click();

	}

	public void waitforcarticon() {
		waitforinvisibility(toastmessage);
	}



}
