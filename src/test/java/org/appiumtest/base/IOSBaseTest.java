package org.appiumtest.base;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URISyntaxException;
import java.time.Duration;
import java.util.Map;
import java.util.Properties;

import org.appiumtest.ios.IOSDriverFactory;
import org.appiumtest.page_objects.ios.HomePage;
import org.appiumtest.utils.AppiumUtils;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class IOSBaseTest extends AppiumServerListener{
	public static IOSDriver driver;
	//private static AppiumDriverLocalService service;
	protected HomePage hp;
	  
	@BeforeSuite(alwaysRun=true)
	  public void setUp() throws IOException, URISyntaxException {
		  
//		  service = new AppiumServiceBuilder()
//				  	//.usingDriverExecutable(new File("/opt/homebrew/bin/node"))
//			        //.withAppiumJS(new File("/opt/homebrew/lib/node_modules/appium/build/lib/main.js"))
//			        .withIPAddress("127.0.0.1")
//			        .usingPort(4723)
//			        .withTimeout(Duration.ofSeconds(20))
//			        //.withArgument(() -> "--allow-insecure", "uiautomator2:chromedriver_autodownload")
//			        .build();

//		  Properties prop = new Properties();
//		  prop.load(new FileInputStream(System.getProperty("user.dir") +"//src//main//java//org//appiumtest//resources//config.properties"));
//		  String ipAddress = prop.getProperty("ipAddress");
//		  String port = prop.getProperty("iOSPort");
//		  
//		  service = startAppiumServer(ipAddress, Integer.parseInt(port));
//		  System.out.println("Starting Appium Server");
//		  service.start();
//		  System.out.println("Appium server started at: " + service.getUrl());
		  
		  driver = IOSDriverFactory.initDriver(service);
		  hp = new HomePage(driver);
	  }
	  

	  
	  
	@AfterSuite(alwaysRun=true)
	  public void tearDown() {
		  IOSDriverFactory.quitDriver();
		  //driver.quit();
//		  if (service != null) {
//			  service.stop();
//			  System.out.println("Appium server stopped.");
//		  }
		  
		  
	  }
		  
}
