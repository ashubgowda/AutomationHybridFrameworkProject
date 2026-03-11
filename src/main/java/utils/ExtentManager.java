package utils;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extent;

    public static ExtentReports getReport() {

        if (extent == null) {
            ExtentSparkReporter reporter =
                    new ExtentSparkReporter("reports/index.html");
            reporter.config().setReportName("Ecommerce Automation");

            extent = new ExtentReports();
            extent.attachReporter(reporter);
        }
        return extent;
    }
}