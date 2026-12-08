package tests;

import base.BaseTest;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;

public class QuickSplitTests extends BaseTest {
    private static final Logger log = LogManager.getLogger(QuickSplitTests.class);
    private static final String MEMBERS = "Alice,Bob,Charlie";

    /** Logs in and creates a uniquely named group; returns the dashboard. */
    private DashboardPage loginAndCreateGroup() {
        DashboardPage dash = new LoginPage(driver).login("demo", "demo123");
        dash.createGroup("Trip" + System.currentTimeMillis(), MEMBERS);
        dash.getGroupTitle();
        return dash;
    }

    @Test(description = "TC01 - User Authentication: valid login shows dashboard")
    public void tc01_validLogin() {
        LoginPage login = new LoginPage(driver);
        login.login("demo", "demo123");
        Assert.assertTrue(login.isLoggedIn(), "Dashboard should be visible after login");
        Assert.assertEquals(login.getWelcomeText(), "Welcome, demo");
    }

    @Test(description = "TC02 - Create Expense Group with valid name and members")
    public void tc02_createGroup() {
        DashboardPage dash = new LoginPage(driver).login("demo", "demo123");
        String name = "Goa Trip " + System.currentTimeMillis();
        dash.createGroup(name, MEMBERS);
        Assert.assertEquals(dash.getGroupTitle(), name);
    }

    @Test(description = "TC03 - Add Expense appears in list and updates balances")
    public void tc03_addExpense() {
        DashboardPage dash = loginAndCreateGroup();
        dash.addExpense("Dinner", "600", "Alice");
        Assert.assertTrue(dash.isExpenseListed("Dinner"), "Expense should be listed");
        Assert.assertTrue(dash.getBalances().contains("Alice: 400.00"), "Alice should be owed 400");
    }

    @Test(description = "TC04 - Input Validation: negative amount is rejected")
    public void tc04_inputValidation() {
        DashboardPage dash = loginAndCreateGroup();
        dash.addExpense("Taxi", "-50", "Bob");
        Assert.assertEquals(dash.getExpenseError(), "Amount must be greater than zero");
        Assert.assertEquals(dash.expenseCount(), 0, "Invalid expense must not be saved");
    }

    @Test(description = "TC05 - Edit and Delete an expense")
    public void tc05_editAndDeleteExpense() {
        DashboardPage dash = loginAndCreateGroup();
        dash.addExpense("Lunch", "300", "Bob");
        dash.editExpense("Lunch", "Brunch", "450");
        Assert.assertTrue(dash.isExpenseListed("Brunch"), "Edited description should show");
        Assert.assertEquals(dash.getExpenseAmount("Brunch"), "450");
        dash.deleteExpense("Brunch");
        Assert.assertTrue(dash.waitUntilExpenseGone("Brunch"), "Expense should be deleted");
    }

    @Test(description = "TC06 - Settle Up clears all balances")
    public void tc06_settleUp() {
        DashboardPage dash = loginAndCreateGroup();
        dash.addExpense("Hotel", "600", "Alice");
        Assert.assertTrue(dash.getBalances().contains("Bob: -200.00"));
        dash.settleUp();
        Assert.assertEquals(dash.getSettleMessage(), "All settled up!");
        String b = dash.getBalances();
        Assert.assertTrue(b.contains("Alice: 0.00") && b.contains("Bob: 0.00") && b.contains("Charlie: 0.00"), "All balances should be zero");
        log.info("Balances after settle: {}", b.replace("\n", " | "));
    }
}
