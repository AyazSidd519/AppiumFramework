package org.appiumtest.page_objects.ios;

import org.appiumtest.utils.AndroidActions;
import org.appiumtest.utils.IOSActions;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class HomePage extends IOSActions{
	IOSDriver driver;
	
	public HomePage(IOSDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver),this);
	}
	
	@iOSXCUITFindBy(accessibility = "Alert Views")
	private WebElement alertViewBtn;
	
	
	public AlertViewPage selectAlertViews() {
		alertViewBtn.click();
		return new AlertViewPage(driver);
	}
	
	
}
