package org.appiumtest.page_objects.android;

import java.util.List;

import org.appiumtest.utils.AndroidActions;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class CartPage extends AndroidActions{
	AndroidDriver driver;
	public CartPage(AndroidDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver),this);
	}
	
	@AndroidFindBy(id= "com.androidsample.generalstore:id/toolbar_title")
	private WebElement appBarText;
	
	@AndroidFindBy(id= "com.androidsample.generalstore:id/productPrice")
	private List<WebElement> listPrices;
	
	@AndroidFindBy(id= "com.androidsample.generalstore:id/totalAmountLbl")
	private WebElement cartTotalAmount;

	@AndroidFindBy(id= "com.androidsample.generalstore:id/termsButton")
	private WebElement termsButton;
	
	@AndroidFindBy(id= "com.androidsample.generalstore:id/alertTitle")
	private WebElement alertTitle;
	
	@AndroidFindBy(id= "android:id/button1")
	private WebElement popupCloseButton;
	
	@AndroidFindBy(className = "android.widget.CheckBox")
	private WebElement checkboxEmail;
	
	@AndroidFindBy(id= "com.androidsample.generalstore:id/btnProceed")
	private WebElement proceedToWebsite;
	
	
	public void verifyAppBarText(String attribute, String value) {
		waitForTextToAppear(appBarText, driver, attribute, value);
	}
	
	public List<WebElement> getlistOfPrices() {
		return listPrices;
	}
	
	public double getProductSum() {
		double totalSum = 0;
		for(WebElement element : listPrices) {
			double price = getFormattedAmount(element.getText());
			totalSum += price;
		}
		System.out.println("Product price Sum: "+totalSum);
		return totalSum;
	}
	
	public double getTotalAmountDisplayed() {
		double totalCartAmount = getFormattedAmount(cartTotalAmount.getText());
		System.out.println("Total cart amount: " + totalCartAmount);
		return totalCartAmount;
	}
	
	public String acceptTermsAndCondtns() throws InterruptedException {
		longPressAction(termsButton);
		Thread.sleep(2000);
		String titleText = alertTitle.getText();
		popupCloseButton.click();
		return titleText;
	}
	
	public void goToWebsitePage() {
		checkboxEmail.click();
		clickAction(proceedToWebsite);
	}
	
	
	
	
	
	
	
	
}
