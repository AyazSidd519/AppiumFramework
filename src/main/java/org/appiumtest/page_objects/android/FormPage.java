package org.appiumtest.page_objects.android;

import java.util.Map;

import org.appiumtest.utils.AndroidActions;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class FormPage extends AndroidActions{
	protected AndroidDriver driver;
	
	public FormPage(AndroidDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver),this);
	}
	
	@AndroidFindBy(id= "com.androidsample.generalstore:id/nameField")
	private WebElement nameField;
	
	@AndroidFindBy(id= "com.androidsample.generalstore:id/radioFemale")
	private WebElement radioFemale;
	
	@AndroidFindBy(id= "com.androidsample.generalstore:id/radioMale")
	private WebElement radioMale;
	
	@AndroidFindBy(id= "com.androidsample.generalstore:id/btnLetsShop")
	private WebElement shopButton;
	
	@AndroidFindBy(id= "com.androidsample.generalstore:id/spinnerCountry")
	private WebElement countryDropdown;
	
	@AndroidFindBy(className= "android.widget.ListView")
	private WebElement countryList;
	
	
	
	
	
	
	
	public void setname(String name) {
		nameField.sendKeys(name);
	}
	
	public void setGender(String gender) {
		if(gender.contains("female")) {
		radioFemale.click();}
		else {
		radioMale.click();}
	}
	
	public void setCountry(String country){
		countryDropdown.click();
		//scrollToText(country);
		scrollToElement(countryList, country);
		driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\""+country+"\")")).click();
//		try {
//			driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\""+country+"\")")).click();
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		
//		finally {
//			tapUsingCoordinate();
//		}
		
	}
	
	public void setActivity() throws InterruptedException {
		driver.executeScript("mobile: startActivity", Map.of(
				  "intent", "com.androidsample.generalstore/com.androidsample.generalstore.MainActivity"
				  ));
		  Thread.sleep(3000);
	}
	
	public ProductCatalogue clickLetsShopButton() {
		shopButton.click();
		return new ProductCatalogue(driver);
	}
	
	

}
