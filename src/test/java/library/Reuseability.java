
package library;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Reuseability {

    public static void capturedScreenShot(WebDriver driver, String screenShotName) {
        try {
            // Save screenshots in a folder inside your project
            String folderPath = "target/screenshots"; // CI-friendly location
            Path dir = Paths.get(folderPath);
            Files.createDirectories(dir); // Create folder if missing

            // Build file path
            Path target = dir.resolve(screenShotName + ".png");

            // Take screenshot and copy
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(src, target.toFile());

            System.out.println("Screenshot saved at: " + target.toAbsolutePath());
        } catch (Exception e) {
            e.printStackTrace(); // Show full error if something fails
        }
    }
}
