package rahulshettyacademy.AbstractComponents;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import rahulshettyacademy.pageobjectmodel.CartPage;
import rahulshettyacademy.pageobjectmodel.MyOrders;
import rahulshettyacademy.pageobjectmodel.ProductCatalog;

public class Abstractcomponent {
	WebDriver driver;
	
	@FindBy(xpath = "//button[contains(@routerlink,'cart')]")
	WebElement cartIcon;
	By ci= By.xpath("//button[contains(@routerlink,'cart')]");
	
	
	@FindBy(xpath = "(//button[@class='btn btn-custom'])[2]")
	WebElement orderMenu;
	By cm= By.xpath("(//button[@class='btn btn-custom'])[2]");


	public Abstractcomponent(WebDriver driver) {
		this.driver = driver;

	}

	public void waitforvisibility(By findBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));

	}

	public void waitforinvisibility(By findBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.invisibilityOfElementLocated((findBy)));

	}
	
	public void waitforClickable(By findBy) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.elementToBeClickable((findBy)));

		
	}
	
	public void waitforWebelementsVisibility(List<WebElement> items) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(7));
		wait.until(ExpectedConditions.visibilityOfAllElements(items));
	}
	
	public void waitforWebelementVisibility(WebElement items) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(7));
		wait.until(ExpectedConditions.visibilityOf(items));
	}
	
	public CartPage clickCarticon() {
		waitforClickable(ci);
		cartIcon.click();
		return new CartPage(driver);

	}
	
	public MyOrders ordersMenu() {
		waitforClickable(cm);
		orderMenu.click();
		return new MyOrders(driver);
	}
	

}
