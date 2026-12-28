package org.appiumtest.utils;

import java.util.Map;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

public class AndroidActions extends AppiumUtils{
	
	AndroidDriver driver;
    public AndroidActions(AndroidDriver driver) {
    	this.driver=driver;
    }
    
    public void clickAction(WebElement ele) {
    driver.executeScript("mobile: clickGesture", Map.of(
			"elementId", ((RemoteWebElement)ele).getId()
			));
    }
    
    public void tapUsingCoordinate() {
    	driver.executeScript(
    	        "mobile: clickGesture",
    	        Map.of(
    	                "x", 20,
    	                "y", 200
    	        )
    	);
    }
	public void longPressAction(WebElement ele) {
		driver.executeScript("mobile: longClickGesture", Map.of(
				"elementId", ((RemoteWebElement)ele).getId(),
				"duration", 2000 //ms
				));
	}
	
	public void scrollToEnd(WebElement ele) {
		
		boolean canScrollMore; 
		do{
			canScrollMore = (boolean)driver.executeScript("mobile: scrollGesture", Map.of(
					"elementId", ((RemoteWebElement) ele).getId(),
					"direction", "down",
					"percent", 1.0,
					"speed", 5000
					));
		}
		while(canScrollMore);
	}
	
	public void scrollToElement(WebElement ele, String text) {
		boolean canScrollMore = true;
		while(canScrollMore) {
			try {
				driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\""+text+"\")"));
				break;
			} catch (Exception e) {
				canScrollMore = (boolean)driver.executeScript("mobile: scrollGesture", Map.of(
						"elementId", ((RemoteWebElement) ele).getId(),
						"direction", "down",
						"percent", 1.0,
						"speed", 5000
						));
			}
		}
	}
	
	public void scrollToText(String text) {
		
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\""+text+"\"))"));
		
	}
	
	
	
	public void swipeAction(WebElement ele, String direction) {
	
	driver.executeScript("mobile : swipeGesture", Map.of(
			"elementId" , ((RemoteWebElement) ele).getId(),
			"direction" , direction,
			"percent" , 0.75
			));
	}
}
