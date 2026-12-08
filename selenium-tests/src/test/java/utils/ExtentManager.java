package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {
    private static ExtentReports extent;
    public static synchronized ExtentReports getInstance() {
        if (extent == null) {
            ExtentSparkReporter spark = new ExtentSparkReporter("reports/ExtentReport.html");
            spark.config().setDocumentTitle("QuickSplit Test Report");
            spark.config().setReportName("Selenium POM Automation");
            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Application", "QuickSplit");
            extent.setSystemInfo("Browser", "Chrome");
        }
        return extent;
    }
}
