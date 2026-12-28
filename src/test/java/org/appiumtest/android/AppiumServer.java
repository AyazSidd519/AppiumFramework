package org.appiumtest.android;

import java.io.File;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.Test;

import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class AppiumServer {
	private static AppiumDriverLocalService service;
	
	public static void startServer() {
		
		/* export ANDROID_HOME=/Users/ejaz/Library/Android/sdk
         * export PATH=/opt/homebrew/bin:$ANDROID_HOME/platform-tools:$PATH
		 * Added this in ~/.zshrc file and 
		 * started eclipse from terminal using "open -a Eclipse"
		 * */
		
//		HashMap<String, String> env = new HashMap<String, String>();
//      env.put("PATH", "/opt/homebrew/bin:" + System.getenv("PATH"));
//      env.put("ANDROID_HOME", "/Users/ejaz/Library/Android/sdk");
        
		service = new AppiumServiceBuilder()
        //.usingDriverExecutable(new File("/opt/homebrew/bin/node"))
        //.withAppiumJS(new File("/opt/homebrew/lib/node_modules/appium/build/lib/main.js"))
        .withIPAddress("127.0.0.1")
        .usingPort(4723)
        //.usingAnyFreePort()
        .withTimeout(Duration.ofMinutes(2))
        //.withEnvironment(env)
        //.withArgument(() -> "--allow-insecure", "uiautomator2:chromedriver_autodownload")
        .build();
		
		System.out.println("Starting Appium Server");
		service.start();
		System.out.println("Appium server started at: " + service.getUrl());
	} 
	
	
    public static void stopServer() {
    	if (service != null) {
            service.stop();
            System.out.println("Appium server stopped.");
            }	
    }

}
