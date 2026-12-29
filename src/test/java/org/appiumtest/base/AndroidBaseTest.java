package org.appiumtest.base;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Map;
import java.util.Properties;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.appiumtest.android.AndroidDriverFactory;
import org.appiumtest.android.AppiumServer;
import org.appiumtest.page_objects.android.FormPage;
import org.appiumtest.utils.AppiumUtils;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.service.local.AppiumDriverLocalService;


public class AndroidBaseTest extends AppiumServerListener{
	//private static AppiumDriverLocalService service;
	public AndroidDriver driver; // ← All child test classes inherit this
	protected FormPage form;

@BeforeSuite(alwaysRun = true)
  public void setUp() throws IOException {
	  //AppiumServer.startServer();
	
	  Properties prop = new Properties();
	  prop.load(new FileInputStream(System.getProperty("user.dir") +"//src//main//java//org//appiumtest//resources//config.properties"));
//	  
//	  // Provide ipAddress from terminal: ejaz@Ejazs-MacBook-Pro AppiumFramework % mvn test -PRegression -DipAddr=127.0.0.1
//	  String ipAddress = System.getProperty("ipAddr") != null ? System.getProperty("ipAddr") : prop.getProperty("ipAddress");
//	  // ipAddress = prop.getProperty("ipAddress");
//	  String port = prop.getProperty("androidPort");
//	  
//	  service = startAppiumServer(ipAddress, Integer.parseInt(port));
//	  System.out.println("Starting Appium Server");
//	  service.start();
//	  System.out.println("Appium server started at: " + service.getUrl());
	  
	  AndroidDriverFactory.getInstance().initDriver(service, prop);
	  driver = AndroidDriverFactory.getInstance().getDriver();
	  //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
	  form = new FormPage(driver);
//	  driver.executeScript("mobile: activateApp", Map.of(
//			  "appId", "com.androidsample.generalstore")); // open background app  com.androidsample.generalstore //io.appium.android.apis
	  //ChromeBrowserFactory.initDriver();
	  //driver = ChromeBrowserFactory.getDriver();
  }


 
 
@AfterSuite(alwaysRun = true)
  public void tearDown() {
//	  ChromeBrowserFactory.quitDriver();
//	  StartAppiumServer.stopServer();
	  System.out.println("Quitting Driver...");
	  driver.quit();
	  //DriverFactory.getInstance().quitDriver();
	  System.out.println("Driver quitting done...");
//	  System.out.println("Stopping Appium Server...");
	  //AppiumServer.stopServer();
//	  if (service != null) {
//          service.stop();
//          System.out.println("Appium server stopped.");
//          }
  }

}
