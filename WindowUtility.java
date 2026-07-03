package com.utility;

import java.util.Set;

import org.openqa.selenium.WebDriver;

public class WindowUtility {
	public static void switchToNewWindow(WebDriver driver) {
		String parent =driver.getWindowHandle();
		Set<String>allWindows=driver.getWindowHandles();
		for(String window:allWindows) {
			if(!window.equals(parent)) {
				driver.switchTo().window(window);
				break;
			}
		}
	}
}
