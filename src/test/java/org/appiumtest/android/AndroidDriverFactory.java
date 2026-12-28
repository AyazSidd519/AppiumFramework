package org.appiumtest.android;



import java.io.IOException;
import java.net.URI;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.Activity;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;

public class AndroidDriverFactory {
	AndroidDriver driver;
	private static volatile AndroidDriverFactory INSTANCE;

    private static ThreadLocal<AndroidDriver> driverThread = new ThreadLocal<>();
    
    private AndroidDriverFactory() {
    	if(INSTANCE != null) { //Handling Reflection Attack
    		throw new IllegalArgumentException("Object already exists!");
    	}
    }

    public static AndroidDriverFactory getInstance() {
		
    	if(INSTANCE == null) {
    		synchronized (AndroidDriverFactory.class) {
				if(INSTANCE == null) {
					INSTANCE = new AndroidDriverFactory();
				}
			}
    	}
    	
    	return INSTANCE;	
    }

	public void initDriver(AppiumDriverLocalService service, Properties prop) throws IOException {
		
        try {
        	System.out.println(prop.getProperty("androidDeviceName"));
            UiAutomator2Options options = new UiAutomator2Options();

            options.setPlatformName("Android");
            options.setDeviceName(prop.getProperty("androidDeviceName"));
            options.setAutomationName("UiAutomator2");
            //options.setUdid("192.168.1.6:40621");
            //options.setApp("//Users//ejaz//Documents//AppiumBasics//appium//src//test//resources//ApiDemos-debug.apk");
            options.setApp(System.getProperty("user.dir") + "//src//test//resources//General-Store.apk");
            options.setChromedriverExecutable(System.getProperty("user.dir") + "///src//test//resources//chromedriver-mac-arm64//chromedriver");
            //options.setChromedriverExecutable("//Users//ejaz//Downloads//chromedriver-mac-arm64//chromedriver");
            
            options.setAppWaitForLaunch(true);
            options.setAppWaitDuration(Duration.ofSeconds(15));
            options.setAppWaitActivity("com.androidsample.generalstore.MainActivity");
//          options.setAppPackage("io.growthschool");
            //options.setAppActivity("io.appium.android.apis.ApiDemos");
            options.setCapability("noReset", true); // if noReset false, and fullReset false, then fresh app installs each time
            options.setCapability("fullReset", false);
            
            //Set Language and Locale
//            options.setLanguage("fr"); //en
//            options.setLocale("FR"); //US
		    
//		    options.setAutoGrantPermissions(true);
		    //options.setCapability("appium:chromedriver_autodownload", true);


            //URI uri = new URI("http://127.0.0.1:4723"); //uri.toURL()
            driver = new AndroidDriver(service.getUrl(),options);
            driverThread.set(driver);


        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public AndroidDriver getDriver() {
        return driverThread.get();
    }

    public void quitDriver() {
    	if(driver != null) {
        driver.quit();
        driverThread.remove();
        }
    }
}
