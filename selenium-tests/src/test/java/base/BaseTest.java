package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.*;
import org.testng.annotations.*;

public class BaseTest {
    protected WebDriver driver;
    protected static final String BASE_URL = System.getProperty("baseUrl", "http://localhost:3000");

    @BeforeMethod
    public void setUp() {
        ChromeOptions o = new ChromeOptions();
        if (Boolean.parseBoolean(System.getProperty("headless", "false")))
            o.addArguments("--headless=new", "--no-sandbox", "--disable-dev-shm-usage", "--window-size=1366,768");
        driver = new ChromeDriver(o);
        driver.manage().window().maximize();
        driver.get(BASE_URL);
    }
    @AfterMethod(alwaysRun = true)
    public void tearDown() { if (driver != null) driver.quit(); }

    public WebDriver getDriver() { return driver; }
}
