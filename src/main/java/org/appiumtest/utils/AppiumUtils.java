package org.appiumtest.utils;


import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

public abstract class AppiumUtils {
	
	private static AppiumDriverLocalService service;
	
	public double getFormattedAmount(String amount) {
		return Double.parseDouble(amount.substring(1));
	}
	
	public void waitForTextToAppear(WebElement ele, AppiumDriver driver, String attribute, String value) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(7));
		wait.until(ExpectedConditions.attributeContains(ele, attribute, value));
	}
	
	public List<HashMap<String, String>> getJsonData(String jsonFilePath) throws IOException {
		String jsonContent = FileUtils.readFileToString(new File(jsonFilePath),StandardCharsets.UTF_8);
		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String, String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>() {
		});
		
		return data;
	}
	
	public AppiumDriverLocalService startAppiumServer(String ipAddress, int port) {
		service = new AppiumServiceBuilder()
			  	//.usingDriverExecutable(new File("/opt/homebrew/bin/node"))
		        //.withAppiumJS(new File("/opt/homebrew/lib/node_modules/appium/build/lib/main.js"))
		        .withIPAddress(ipAddress)
		        .usingPort(port)
		        .withTimeout(Duration.ofSeconds(20))
		        //.withArgument(() -> "--allow-insecure", "uiautomator2:chromedriver_autodownload")
		        .build();
		
		return service;
	}
	
	public String getScreenshotPath(String testcaseName, AppiumDriver driver) throws IOException {
		File src = driver.getScreenshotAs(OutputType.FILE);
		String destFile = System.getProperty("user.dir") + "//screenshots//" + testcaseName +"_"+System.currentTimeMillis()+ ".png";
		FileUtils.copyFile(src, new File(destFile));
		return destFile;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
