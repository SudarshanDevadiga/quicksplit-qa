package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

public class DashboardPage extends BasePage {
    private final By groupName = By.id("group-name");
    private final By groupMembers = By.id("group-members");
    private final By createGroupBtn = By.id("create-group-btn");
    private final By groupTitle = By.id("group-title");
    private final By expDesc = By.id("expense-desc");
    private final By expAmount = By.id("expense-amount");
    private final By expPaidBy = By.id("expense-paidby");
    private final By saveBtn = By.id("save-expense-btn");
    private final By expError = By.id("expense-error");
    private final By balances = By.id("balances");
    private final By settleBtn = By.id("settle-btn");
    private final By settleMsg = By.id("settle-msg");
    private final By rows = By.cssSelector("#expense-list tr");

    public DashboardPage(WebDriver driver) { super(driver); }

    private String rowXpath(String desc) {
        return "//tbody[@id='expense-list']/tr[td[1][normalize-space()='" + desc + "']]";
    }

    // ---- Groups ----
    public void createGroup(String name, String members) {
        log.info("Creating group '{}' with members {}", name, members);
        type(groupName, name);
        type(groupMembers, members);
        click(createGroupBtn);
    }
    public String getGroupTitle() { return textWhenPresent(groupTitle); }

    // ---- Expenses ----
    public void addExpense(String desc, String amount, String paidBy) {
        log.info("Saving expense desc='{}' amount='{}' paidBy='{}'", desc, amount, paidBy);
        type(expDesc, desc);
        type(expAmount, amount);
        new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(expPaidBy))).selectByVisibleText(paidBy);
        click(saveBtn);
    }
    public void editExpense(String oldDesc, String newDesc, String newAmount) {
        log.info("Editing expense '{}'", oldDesc);
        click(By.xpath(rowXpath(oldDesc) + "//button[@class='edit-btn']"));
        type(expDesc, newDesc);
        type(expAmount, newAmount);
        click(saveBtn);
    }
    public void deleteExpense(String desc) {
        log.info("Deleting expense '{}'", desc);
        click(By.xpath(rowXpath(desc) + "//button[@class='delete-btn']"));
    }
    public boolean isExpenseListed(String desc) { return isVisible(By.xpath(rowXpath(desc))); }
    public boolean waitUntilExpenseGone(String desc) {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath(rowXpath(desc))));
    }
    public String getExpenseAmount(String desc) { return text(By.xpath(rowXpath(desc) + "/td[2]")); }
    public int expenseCount() { return driver.findElements(rows).size(); }
    public String getExpenseError() { return textWhenPresent(expError); }

    // ---- Balances / Settle ----
    public String getBalances() { return textWhenPresent(balances); }
    public void settleUp() { click(settleBtn); }
    public String getSettleMessage() { return textWhenPresent(settleMsg); }
}
