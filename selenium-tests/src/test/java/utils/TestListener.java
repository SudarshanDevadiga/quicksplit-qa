package utils;

import base.BaseTest;
import com.aventstack.extentreports.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.*;

public class TestListener implements ITestListener {
    private static final Logger log = LogManager.getLogger(TestListener.class);
    private static final ExtentReports extent = ExtentManager.getInstance();
    private static final ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Override public void onTestStart(ITestResult r) {
        log.info("=== START: {} ===", r.getName());
        test.set(extent.createTest(r.getName(), r.getMethod().getDescription()));
    }
    @Override public void onTestSuccess(ITestResult r) {
        log.info("=== PASS: {} ===", r.getName());
        test.get().pass("Test passed");
        attachScreenshot(r, "PASS");
    }
    @Override public void onTestFailure(ITestResult r) {
        log.error("=== FAIL: {} ===", r.getName(), r.getThrowable());
        test.get().fail(r.getThrowable());
        attachScreenshot(r, "FAIL");
    }
    @Override public void onTestSkipped(ITestResult r) {
        log.warn("=== SKIP: {} ===", r.getName());
        if (test.get() != null) test.get().skip("Test skipped");
    }
    @Override public void onFinish(ITestContext c) { extent.flush(); }

    private void attachScreenshot(ITestResult r, String status) {
        if (r.getInstance() instanceof BaseTest) {
            String path = ScreenshotUtil.capture(((BaseTest) r.getInstance()).getDriver(), r.getName() + "_" + status);
            if (path != null) test.get().addScreenCaptureFromPath(path);
        }
    }
}
