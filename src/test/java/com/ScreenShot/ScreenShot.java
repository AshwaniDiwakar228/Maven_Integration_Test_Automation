package com.ScreenShot;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import utility.Helper;

public class ScreenShot {
	public WebDriver driver;

	@Test
	public void Browser() throws InterruptedException, IOException {
		driver = Helper.startBrowser("Chrome");
		driver.get("https://www.easemytrip.com");

		TakesScreenshot ts = (TakesScreenshot) driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(source, new File("./Screenshot/ScreenShots.png"));
		System.out.println("Captured ScreenShot Successfully");
		driver.quit();
	}
}
