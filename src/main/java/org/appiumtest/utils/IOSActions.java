package org.appiumtest.utils;

import java.util.List;
import java.util.Map;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;

public class IOSActions extends AppiumUtils {
	
	IOSDriver driver;
    public IOSActions(IOSDriver driver) {
    	this.driver=driver;
    }
    
    public void launchAppAction(String bundleId) {
	    driver.executeScript("mobile: launchApp", Map.of(
	    		"bundleId", ""+bundleId+"")); // launching another app using bundleId
		driver.activateApp(""+bundleId+""); // Activating the launched app using bundleId
    }
    
    
    public void pessHomeButtonAction() {
		driver.executeScript("mobile: pressButton", Map.of(
				"name", "home" // or "volumeUp"
				));
    }
    
    public void tapUsingCordinateAction(List<WebElement> list) {
    	Rectangle rect = list.get(0).getRect();

		int centerX = rect.getX() + rect.getWidth() / 2;
		int centerY = rect.getY() + rect.getHeight() / 2;
    	driver.executeScript("mobile: tap", Map.of(
    		    "x", centerX,
    		    "y", centerY
    		));
    }
    
    public void clickAction(WebElement ele) {
    	driver.executeScript("mobile: click", Map.of(
    			"elementId", ((RemoteWebElement)ele).getId()
    			));
    }
	public void longPressAction(WebElement ele) {
		driver.executeScript("mobile: touchAndHold", Map.of(
				"elementId", ((RemoteWebElement) ele).getId(),
				"duration", 5 //in seconds
				));
	}
	
	public void scrollAction(WebElement ele){
		driver.executeScript("mobile: scroll", Map.of(
				"elementId", ((RemoteWebElement) ele).getId(),
				"predicateString", "type == 'XCUIElementTypeTable'",
				"direction", "down"
				));	
	}
	
	public void scrollAction(String predicate){
		driver.executeScript("mobile: scroll", Map.of(
				"predicateString", ""+predicate+"", //type == 'XCUIElementTypeTable'
				"direction", "down"
				));	
	}
	
	
	public void swipeAction(WebElement ele, String direction) {
		
		driver.executeScript("mobile : swipe", Map.of(
				"elementId" , ((RemoteWebElement) ele).getId(),
				"direction" , direction
				//"percent" , 0.75
				));
		}
	
	public void swipeAction(String fromX, String fromY, String toX, String toY) {
		driver.executeScript("mobile: dragFromToForDuration", Map.of(
			    "duration", 0.5,   // seconds
			    "fromX", fromX, //600
			    "fromY", fromY, //200
			    "toX", toX, //200
			    "toY", toY //200
				));
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	public void scrollToEnd(WebElement ele) {
		
		boolean canScrollMore; 
		do{
			canScrollMore = (boolean)driver.executeScript("mobile: scroll", Map.of(
					"elementId", ((RemoteWebElement) ele).getId(),
					"direction", "down",
					"percent", 1.0,
					"speed", 5000
					));
		}
		while(canScrollMore);
	}
	
	public void scrollToElement(WebElement ele, String predicate) {
		boolean canScrollMore = true;
		while(canScrollMore) {
			try {
				driver.findElement(AppiumBy.iOSNsPredicateString(""+predicate+""));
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
		
}
