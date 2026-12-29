package org.appiumtest.base;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.appiumtest.utils.AppiumUtils;
import org.testng.IExecutionListener;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class AppiumServerListener extends AppiumUtils implements IExecutionListener {

    protected static AppiumDriverLocalService service;

    @Override
    public void onExecutionStart(){

        System.out.println("Starting Appium Server...");
        
        Properties prop = new Properties();
  	  	try {
			prop.load(new FileInputStream(System.getProperty("user.dir") +"//src//main//java//org//appiumtest//resources//config.properties"));
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
  	  
  	  	// Provide ipAddress from terminal: ejaz@Ejazs-MacBook-Pro AppiumFramework % mvn test -PRegression -DipAddr=127.0.0.1
  	  	String ipAddress = System.getProperty("ipAddr") != null ? System.getProperty("ipAddr") : prop.getProperty("ipAddress");
  	  	// ipAddress = prop.getProperty("ipAddress");
  	  	String port = prop.getProperty("androidPort");
  	  
  	  	service = startAppiumServer(ipAddress, Integer.parseInt(port));
  	  	System.out.println("Starting Appium Server...");
  	  	
  	  	service.start();
        
  	  	System.out.println("Appium Server Started!");
    }

    @Override
    public void onExecutionFinish() {

        System.out.println("Stopping Appium Server...");

        if (service != null && service.isRunning()) {
        	service.stop();
        }

        System.out.println("Appium Server Stopped!");
    }
}