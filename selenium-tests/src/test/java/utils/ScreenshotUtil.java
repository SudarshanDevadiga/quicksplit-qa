package utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import java.io.File;
import java.nio.file.*;

public class ScreenshotUtil {
    private static final Logger log = LogManager.getLogger(ScreenshotUtil.class);

    /** Saves a screenshot and returns its path relative to reports/ExtentReport.html */
    public static String capture(WebDriver driver, String name) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String file = name + "_" + System.currentTimeMillis() + ".png";
            Path dest = Paths.get("reports", "screenshots", file);
            Files.createDirectories(dest.getParent());
            Files.copy(src.toPath(), dest, StandardCopyOption.REPLACE_EXISTING);
            log.info("Screenshot saved: {}", dest);
            return "screenshots/" + file;
        } catch (Exception e) {
            log.error("Could not capture screenshot", e);
            return null;
        }
    }
}
