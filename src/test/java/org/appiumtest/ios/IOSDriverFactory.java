package org.appiumtest.ios;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import io.appium.java_client.service.local.AppiumDriverLocalService;

public class IOSDriverFactory {
	public static IOSDriver driver;
	
	public static IOSDriver initDriver(AppiumDriverLocalService service) throws MalformedURLException, URISyntaxException{
		
		XCUITestOptions options = new XCUITestOptions();
		options.setPlatformName("iOS");
		options.setDeviceName("iPhone 17e");
		options.setAutomationName("XCUITest");
		options.setPlatformVersion("26.4");
		//options.setApp(System.getProperty("user.dir")+"//src//test//resources//TestApp 3.app");
		options.setApp(System.getProperty("user.dir")+"//src//test//resources//UIKitCatalog.app"); //The file extension for an iOS app package is .ipa (iOS App Store Package). ||  .app is an Apple application bundle 
//		options.setBundleId("com.apple.mobileslideshow"); // for pre-installed Apps
		options.setWdaLaunchTimeout(Duration.ofSeconds(30));
		options.setWdaConnectionTimeout(Duration.ofSeconds(30));
		options.setUseNewWDA(false);
		options.setWaitForIdleTimeout(Duration.ofSeconds(5)); // replaces the old "waitForQuiescence" capability

		//Real iOS device testing: Also need to install libimobiledevice and ios-deploy
//		options.setCapability("xcodeOrgId", "ABCD123456");
//		options.setCapability("xcodeSigningId", "Apple Development"); // OLD: "iPhone Developer", NEW: "Apple Development"
//		options.setCapability("udid", "DCF971B3-8CE3-4780-B434-894BB5942E09"); //from simulator device, should be real device
//		options.setCapability("updateWDABundleId", "com.ejaz.webdriveragentrunner"); //Till here
		
		
//		options.setUdid("deviceUdid");
//		options.setUpdatedWdaBundleId("com.ejaz.webdriveragentrunner");
//		options.setWdaEventloopIdleDelay(Duration.ofSeconds(2));
//		options.setWdaStartupRetries(3);
//		options.setWdaStartupRetryInterval(Duration.ofSeconds(10));
//	    options.setCapability("noReset", true); //If noReset false, fullReset is true --> fresh simulator opens with fresh app install
//		options.setCapability("fullReset", false); // if these caps are not mentioned, only fresh app installs
//		options.setUsePrebuiltWda(true); // faster startup
//		options.setDerivedDataPath("/Users/ejaz/Library/Developer/Xcode/DerivedData");
//		options.setShouldUseSingletonTestManager(true);
//		options.setAutoDismissAlerts(true);
		
//		//Set Language and Locale
//		options.setLanguage("fr");
//		options.setLocale("fr_FR");
		/*
		 * TestFlight builds often disable accessibility IDs
		 * Ask dev team to enable: accessibilityIdentifier
		 * 
		 * */

	    
	    driver = new IOSDriver(service.getUrl(), options); //new URI("http://127.0.0.1:4723").toURL()
	    return driver;
	}
	
//	public static AppiumDriver getDriver() {
//		return driver;
//	}
	
	public static void quitDriver() {
		if (driver != null) {
			driver.quit();
		}
	}
}
