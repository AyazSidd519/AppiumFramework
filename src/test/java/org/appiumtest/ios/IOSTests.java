package org.appiumtest.ios;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.appiumtest.base.IOSBaseTest;
import org.appiumtest.page_objects.ios.AlertViewPage;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.appium.java_client.AppiumBy;

public class IOSTests extends IOSBaseTest {

	@Test(groups= {"regression"})
	public void testIOS() throws InterruptedException {
		Thread.sleep(4000);
		AlertViewPage alertView  = hp.selectAlertViews();
		alertView.openTextEntry();
		alertView.fillTextEntry("Appium is the best!");
		alertView.saveText();
		alertView.openConfirmPopup();
		String confirmText = alertView.getConfirmText();
		//System.getProperty("msgText") :- Gets the string 'msgText' value from the jenkins parameter and returns here
		//Jenkins maven goals setup: clean test -Dtest=IOSTests -DmsgText="${msgText}"
		String message = System.getProperty("msgText") != null ? System.getProperty("msgText") : "A message should be a short, complete sentence."; // run using 'mvn test -Dtest=IOSTests -DmsgText="A message should be a short, complete sentence." '
		System.out.println("Message is: " + confirmText);
		Assert.assertEquals(confirmText, message);
		alertView.confirmTextPopup();
		driver.navigate().back();
		//driver.quit();
		//driver.terminateApp(message)
		
		
		
//		System.out.println(driver.getPageSource());
//		driver.findElement(AppiumBy.accessibilityId("Alert Views")).click();
//		driver.findElement(AppiumBy.iOSNsPredicateString("name == 'Text Entry'")).click();
//		driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypeStaticText[`name == 'Text Entry'`]")).click();
//		driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypeAlert")).sendKeys("Appium is the best!");
//		driver.findElement(AppiumBy.iOSClassChain("**/XCUIElementTypeButton[`label == 'OK'`]")).click();
//		driver.findElement(AppiumBy.iOSNsPredicateString("type=='XCUIElementTypeStaticText' AND value=='Confirm / Cancel'")).click();
//		driver.findElement(AppiumBy.iOSNsPredicateString("type=='XCUIElementTypeStaticText' AND value BEGINSWITH[c] 'confirm'")).click(); //[c] is for ignore case
//		driver.findElement(AppiumBy.iOSNsPredicateString("type=='XCUIElementTypeStaticText' AND value ENDSWITH[c] 'Cancel'")).click();
		
		/*
		 *  "type == 'XCUIElementTypeButton' AND name CONTAINS 'Log'"
		 *  "name CONTAINS 'og'"
		 *  "name CONTAINS[c] 'login'"
		 *  "**XCUIElementTypeCell[`name CONTAINS 'Order'`]" --> iOSClassChain
		 *  Child Hierarchy: **XCUIElementTypeCell[`name == 'Products'`]/XCUIElementTypeButton
		 *  Index Based: **XCUIElementTypeCell[2]
		 * */
		
		
		
		
		
//		String confirmText = driver.findElement(AppiumBy.iOSNsPredicateString("type=='XCUIElementTypeStaticText' AND name CONTAINS[c] 'Complete'")).getText();
//		String confirmText = driver.findElement(AppiumBy.iOSNsPredicateString("name BEGINSWITH[c] 'A Message'")).getText();		
//		
//		//System.getProperty("msgText") :- Gets the string 'msgText' value from the jenkins parameter and returns here
//		String message = System.getProperty("msgText") != null ? System.getProperty("msgText") : "A message should be a short, complete sentence."; // run using 'mvn test -Dtest=IOSTests -DmsgText="A message should be a short, complete sentence." '
//		System.out.println("Message is: " + confirmText);
//		Assert.assertEquals(confirmText, message);
//		driver.findElement(AppiumBy.iOSNsPredicateString("name == 'Confirm'")).click();
		
	}
}
