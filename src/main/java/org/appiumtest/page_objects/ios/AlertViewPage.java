package org.appiumtest.page_objects.ios;

import org.appiumtest.utils.AndroidActions;
import org.appiumtest.utils.IOSActions;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;

public class AlertViewPage extends IOSActions{
	IOSDriver driver;
	
	public AlertViewPage(IOSDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver),this);
	}
	
	@iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeStaticText[`name == 'Text Entry'`]")
	private WebElement textEntryBtn;
	
	@iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeAlert")
	private WebElement fillText;
	
	@iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeButton[`label == 'OK'`]")
	private WebElement saveText;
	
	@iOSXCUITFindBy(iOSNsPredicate = "type=='XCUIElementTypeStaticText' AND value BEGINSWITH[c] 'confirm'")
	private WebElement confirmMenuBtn;
	
	@iOSXCUITFindBy(iOSNsPredicate = "name BEGINSWITH[c] 'A Message'")
	private WebElement confirmText;
	
	@iOSXCUITFindBy(iOSNsPredicate = "name == 'Confirm'")
	private WebElement confirmBtn;
	
	public void openTextEntry() {
		textEntryBtn.click();
	}

	public void fillTextEntry(String text) {
		fillText.sendKeys(text);
	}
	
	public void saveText() {
		saveText.click();
	}
	
	public void openConfirmPopup() {
		confirmMenuBtn.click();
	}
	
	public String getConfirmText() {
		return confirmText.getText();
	}
	
	public void confirmTextPopup() {
		confirmBtn.click();
	}
	
	
}
