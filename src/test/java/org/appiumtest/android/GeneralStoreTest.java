package org.appiumtest.android;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.appiumtest.base.AndroidBaseTest;
import org.appiumtest.base.ExtentReporterNG;
import org.appiumtest.page_objects.android.CartPage;
import org.appiumtest.page_objects.android.ProductCatalogue;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.android.nativekey.PressesKey;
import io.appium.java_client.remote.SupportsContextSwitching;


public class GeneralStoreTest extends AndroidBaseTest {
	//AndroidDriver driver;
//ExtentReports extent;
//ExtentTest test;
//	@BeforeMethod    
//	public void pre_Setup() throws InterruptedException {
//		  // Can do this if both test in this class needs the same page from start
//		  //Start Any Specific Activity directly // < adb shell dumpsys window | grep -E 'mCurrentFocus' >  to get the current activity and package name
//		  driver.executeScript("mobile: startActivity", Map.of(
//				  "intent", "com.androidsample.generalstore/com.androidsample.generalstore.MainActivity"
//				  ));
//		  Thread.sleep(3000);
//	}
	
	@Test (priority=1, dataProvider = "getPIIData", groups= {"smoke", "regression"}, timeOut=40000)
	public void fillFormGeneralStore(HashMap<String, String> input) throws InterruptedException {
		//test = ExtentReporterNG.getReporterObject().createTest("fillFormGeneralStore");
		//test.info("Starting test...");
		//test.fail("Test failed...");
		//FormPage form = new FormPage(driver); declared in BaseTest class
		form.setname(input.get("name"));
		form.setGender(input.get("gender"));
		//form.setGender("male");
		form.setCountry(input.get("country"));
		Thread.sleep(2000);
		
		
//		ProductCatalogue pc = form.clickLetsShopButton();
//		Thread.sleep(3000);
//		pc.addItemsToCartByIndex(0);
//		pc.addItemsToCartByIndex(1);
//		CartPage cartPage = pc.goToCartPage();
//		cartPage.verifyAppBarText("text", "Cart");
//		double productSum = cartPage.getProductSum();
//		double cartTotal = cartPage.getTotalAmountDisplayed();
//		Assert.assertEquals(productSum, cartTotal);
//		String titleText = cartPage.acceptTermsAndCondtns();
//		System.out.println("#########" +titleText+ "###########");
//		Assert.assertEquals(titleText, "Terms Of Conditions", "Alert title is not matching");
//		cartPage.goToWebsitePage();
		
		
		//Thread.sleep(5000);
		
		
		
		
		
//		Set<String> sch = driver.getContextHandles();
//		for(String context : sch) {
//			System.out.println("Context: " + context);
//		}
//		
//		((SupportsContextSwitching) driver).context("WEBVIEW_com.androidsample.generalstore");
//		driver.findElement(By.name("q")).sendKeys("Appium");
//		driver.findElement(By.name("q")).sendKeys(Keys.ENTER);
//		Thread.sleep(5000);
//		//Switch back to native app
//		((PressesKey) driver).pressKey(new KeyEvent(AndroidKey.BACK));
//		((SupportsContextSwitching) driver).context("NATIVE_APP");
//		Thread.sleep(5000);
		
		
//		driver.findElement(AppiumBy.id("com.androidsample.generalstore:id/spinnerCountry")).click();
//		Thread.sleep(2000);
//		WebElement scrollableElement = driver.findElement(AppiumBy.className("android.widget.ListView"));
//		
//		boolean canScrollMore = true;
//		while(canScrollMore) {
//			try {
//				driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"Angola\")")).click();
//				break;
//			} catch (Exception e) {
//				canScrollMore = (boolean)driver.executeScript("mobile: scrollGesture", Map.of(
//						"elementId", ((RemoteWebElement) scrollableElement).getId(),
//						"direction", "down",
//						"percent", 1.0,
//						"speed", 5000
//						));
//			}
//		}
		//driver.findElement(AppiumBy.xpath("//android.widget.TextView[@text='India']")).click();
		//Scroll till India is visible and then click on it
		//driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"India\"))")).click();
		
//		driver.findElement(AppiumBy.id("com.androidsample.generalstore:id/nameField")).sendKeys("Ejaz");
//		driver.findElement(AppiumBy.id("com.androidsample.generalstore:id/radioFemale")).click();
//		driver.findElement(AppiumBy.id("com.androidsample.generalstore:id/radioMale")).click();
//		driver.findElement(AppiumBy.id("com.androidsample.generalstore:id/btnLetsShop")).click();
		//Get the toast message text and print it
//		String toastMessage = driver.findElement(AppiumBy.xpath("(//android.widget.Toast)[1]")).getAttribute("name");
//		System.out.println("Toast message: " + toastMessage);
//		Assert.assertEquals(toastMessage, "Please enter your name", "Assertion failed");
		
//		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"Jordan 6 Rings\"))"));
//		
//		int countAddToCart = driver.findElements(AppiumBy.id("com.androidsample.generalstore:id/productAddCart")).size();
//		
//		for(int i=0; i<countAddToCart; i++) {
//			String productName = driver.findElements(AppiumBy.id("com.androidsample.generalstore:id/productName")).get(i).getText();
//			
//			if(productName.equalsIgnoreCase("Jordan 6 Rings")) {
//				driver.findElements(AppiumBy.id("com.androidsample.generalstore:id/productAddCart")).get(i).click();
//				break;
//			}
//		}
		
		
//		String productNameInCart = driver.findElement(AppiumBy.id("com.androidsample.generalstore:id/productName")).getText();
//		Assert.assertEquals(productNameInCart, "Jordan 6 Rings", "Product is in cart");
//		Thread.sleep(2000);
//		List<WebElement> list = driver.findElements(AppiumBy.id("com.androidsample.generalstore:id/productAddCart"));
//		for(WebElement element : list) {
//			element.click();
//		}
		
//		driver.findElement(AppiumBy.id("com.androidsample.generalstore:id/appbar_btn_cart")).click();
//		Thread.sleep(2000);
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(7));
//		wait.until(ExpectedConditions.attributeContains(driver.findElement(AppiumBy.id("com.androidsample.generalstore:id/toolbar_title")),"text","Cart"));
//
//		List<WebElement> listPrices = driver.findElements(AppiumBy.id("com.androidsample.generalstore:id/productPrice"));
//		double totalSum = 0;
//		for(WebElement element : listPrices) {
//			String prices = element.getText();
//			double price = Double.parseDouble(prices.substring(1));
//			totalSum += price;
//		}
//		
//		double totalCartAmount = Double.parseDouble(driver.findElement(AppiumBy.id("com.androidsample.generalstore:id/totalAmountLbl")).getText().substring(1));
//		System.out.println("Total sum of products: " + totalSum);
//		System.out.println("Total cart amount: " + totalCartAmount);
//		Assert.assertEquals(totalSum, totalCartAmount);
//		
//		//LongPress Gesture
//		WebElement ele = driver.findElement(AppiumBy.id("com.androidsample.generalstore:id/termsButton"));
//		driver.executeScript("mobile: longClickGesture", Map.of(
//				"elementId", ((RemoteWebElement)ele).getId(),
//				"duration", 2000 //ms
//				));
//		
		//File srcFile =  driver.getScreenshotAs(OutputType.FILE);
//		//Verify message after long press
//		String alertTitle = driver.findElement(AppiumBy.id("com.androidsample.generalstore:id/alertTitle")).getText();
//		Assert.assertEquals(alertTitle, "Terms Of Conditions", "Alert title is not matching");
//		
//		driver.findElement(AppiumBy.id("android:id/button1")).click();
//		
//		driver.findElement(AppiumBy.className("android.widget.CheckBox")).click();
//		WebElement btnProceed = driver.findElement(AppiumBy.id("com.androidsample.generalstore:id/btnProceed"));
//		
//		//Click Gesture
//		driver.executeScript("mobile: clickGesture", Map.of(
//				"elementId", ((RemoteWebElement)btnProceed).getId()
//				));

		//Context Switch to WebView
		//Thread.sleep(5000);
//		Set<String> sch = driver.getContextHandles();
//		for(String context : sch) {
//			System.out.println("Context: " + context);
//		}
//		
//		driver.context("WEBVIEW_com.androidsample.generalstore");
//		Thread.sleep(2000);
//		driver.findElement(By.name("q")).sendKeys("Appium");
//		driver.findElement(By.name("q")).sendKeys(Keys.ENTER);
//		Thread.sleep(5000);
//		//Switch back to native app
//		driver.pressKey(new KeyEvent(AndroidKey.BACK));
//		((SupportsContextSwitching) driver).context("NATIVE_APP");
//		Thread.sleep(5000);
		
		
	}
	@DataProvider(name = "getPIIData")
	public Object[][] getData() throws IOException{
		
		List<HashMap<String, String>> data = getJsonData(System.getProperty("user.dir") + "//src//test//java//org//appiumtest//testdata//apptestdata.json");
		return new Object[][] {
			// {"Ejaz Sidd", "male", "Argentina"},
			// {"Saba", "female", "Australia"}
			{data.get(0)}, {data.get(1)}
		};
	}
	
	@BeforeMethod(alwaysRun = true)
	public void pre_Setup() throws InterruptedException {
		  // Can do this if both test in this class needs the same page from start
		  /*Start Any Specific Activity directly // < adb shell dumpsys window | grep -E 'mCurrentFocus' >  to get the current activity and package name
		  * In case of multiple connected devices, use: adb -s 192.168.1.6:40147 shell dumpsys window | grep -E 'mCurrentFocus' 
		  */
		form.setActivity();
	}
	
//	@AfterMethod(alwaysRun = true)
//	public void updateTestResult(ITestResult result) throws IOException {
//
//	    if (result.getStatus() == ITestResult.SUCCESS) {
//
//	        test.pass("Test Passed");
//
//	    } else if (result.getStatus() == ITestResult.FAILURE) {
//
//	        test.fail("Test Failed");
//	        test.fail(result.getThrowable());
//	        
//	        File screenshotDir = new File(
//	                System.getProperty("user.dir") + "/screenshots");
//
//	        if (!screenshotDir.exists()) {
//	            screenshotDir.mkdirs();
//	        }
//
//	        // Capture screenshot
//	        File src = driver.getScreenshotAs(OutputType.FILE);
//
//	        // Save screenshot
//	        File dest = new File(screenshotDir, result.getMethod().getMethodName() + ".png");
//
//	        FileUtils.copyFile(src, dest);
//
//	        // Attach screenshot to Extent Report
//	        test.addScreenCaptureFromPath(dest.getAbsolutePath(), "Failed Screenshot");
//	        
//
//	    } else if (result.getStatus() == ITestResult.SKIP) {
//
//	        test.skip("Test Skipped");
//	        test.skip(result.getThrowable());
//	    }
//	}
	
	@Test (priority=2, groups = {"regression"}, dependsOnMethods = {"fillFormGeneralStore"})
	public void gotoWeb() throws InterruptedException {
		System.out.println("running gotoWeb");
		//FormPage form = new FormPage(driver); declared in BaseTest class
		form.setname("Ejaz");
		form.setGender("female");
		//form.setGender("male");
		form.setCountry("Australia");
		ProductCatalogue pc = form.clickLetsShopButton();
		Thread.sleep(4000);
		pc.addItemsToCartByIndex(0);
		pc.addItemsToCartByIndex(1);
		CartPage cartPage = pc.goToCartPage();
		cartPage.verifyAppBarText("text", "Cart");
		double productSum = cartPage.getProductSum();
		double cartTotal = cartPage.getTotalAmountDisplayed();
		Assert.assertEquals(productSum, cartTotal);
		String titleText = cartPage.acceptTermsAndCondtns();
		System.out.println("#########" +titleText+ "###########");
		Assert.assertEquals(titleText, "Terms Of Conditions", "Alert title is not matching");
		cartPage.goToWebsitePage();
		
		//Context Switch to WebView
				Thread.sleep(5000);
				Set<String> sch = driver.getContextHandles();
				for(String context : sch) {
					System.out.println("Context: " + context);
				}
				
				((SupportsContextSwitching) driver).context("WEBVIEW_com.androidsample.generalstore");
				driver.findElement(By.name("q")).sendKeys("Appium");
				driver.findElement(By.name("q")).sendKeys(Keys.ENTER);
				Thread.sleep(5000);
				//Switch back to native app
				((PressesKey) driver).pressKey(new KeyEvent(AndroidKey.BACK));
				((SupportsContextSwitching) driver).context("NATIVE_APP");
	}
	
}
