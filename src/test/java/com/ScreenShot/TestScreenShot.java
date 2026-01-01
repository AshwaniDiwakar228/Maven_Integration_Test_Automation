
package com.ScreenShot;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import library.Reuseability;
import utility.Helper;

public class TestScreenShot {
	public WebDriver driver;

	@Test
	public void ScreenShot() throws InterruptedException {
		driver = Helper.startBrowser("Chrome");
		driver.get("https://practicetestautomation.com/practice-test-login/");

		Reuseability.capturedScreenShot(driver, "Launch_Application");

		driver.findElement(By.id("username")).sendKeys("student");
		driver.findElement(By.name("password")).sendKeys("Password123");
		Thread.sleep(2000);
		// driver.findElement(By.xpath("/html/body/div/div/section/section/div[1]/button")).click();
		driver.findElement(By.xpath("//button[@id='submit']")).click();

		Reuseability.capturedScreenShot(driver, "After_Login");

		driver.quit();

	}

}
