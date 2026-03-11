package listeners;

import org.testng.*;
import com.aventstack.extentreports.*;

import base.BaseTest;
import utils.ExcelUtils;
import utils.ExtentManager;

public class TestListener extends BaseTest implements ITestListener {

	ExtentReports extent = ExtentManager.getReport();
	ExtentTest test;

	@Override
	public void onTestStart(ITestResult result) {
		test = extent.createTest(result.getMethod().getMethodName());
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		test.pass("Test Passed");
		try {
			ExcelUtils.updateStatus(1, "PASS");
		} catch (Exception e) {
		}
	}

	@Override
	public void onTestFailure(ITestResult result) {

		test.fail(result.getThrowable());

		try {
			String path = captureScreenshot(result.getMethod().getMethodName());
			test.addScreenCaptureFromPath(path);
			ExcelUtils.updateStatus(1, "FAIL");
		} catch (Exception e) {
		}
	}

	@Override
	public void onFinish(ITestContext context) {
		extent.flush();
	}
}