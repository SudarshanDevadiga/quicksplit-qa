package pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected static final Logger log = LogManager.getLogger(BasePage.class);

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    protected void type(By locator, String text) {
        log.info("Typing '{}' into {}", text, locator);
        WebElement e = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        e.clear();
        e.sendKeys(text);
    }
    protected void click(By locator) {
        log.info("Clicking {}", locator);
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }
    protected String text(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
    }
    protected boolean isVisible(By locator) {
        try { return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed(); }
        catch (TimeoutException e) { return false; }
    }
    /** Waits until the element contains text (used for async error/success messages). */
    protected String textWhenPresent(By locator) {
        wait.until(d -> !d.findElement(locator).getText().isBlank());
        return driver.findElement(locator).getText();
    }
}
