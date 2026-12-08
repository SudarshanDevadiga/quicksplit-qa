package pages;

import org.openqa.selenium.*;

public class LoginPage extends BasePage {
    private final By username = By.id("username");
    private final By password = By.id("password");
    private final By loginBtn = By.id("login-btn");
    private final By error = By.id("login-error");
    private final By welcome = By.id("welcome");

    public LoginPage(WebDriver driver) { super(driver); }

    public DashboardPage login(String user, String pass) {
        log.info("Logging in as {}", user);
        type(username, user);
        type(password, pass);
        click(loginBtn);
        return new DashboardPage(driver);
    }
    public boolean isLoggedIn() { return isVisible(welcome); }
    public String getWelcomeText() { return text(welcome); }
    public String getError() { return textWhenPresent(error); }
}
