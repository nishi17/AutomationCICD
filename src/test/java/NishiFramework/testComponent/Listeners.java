package NishiFramework.testComponent;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import NishiFramework.resources.ExtendReportTestNg;

public class Listeners extends BaseTest implements ITestListener {

	ExtentTest test;// because of thread no need to store anything here if we run test parallel

	ExtentReports reports = ExtendReportTestNg.getReportObject();
	ThreadLocal<ExtentTest> thread = new ThreadLocal<ExtentTest>(); // no need if test is not running parallel

	@Override
	public void onTestStart(ITestResult result) {
		ITestListener.super.onTestStart(result);

		test = reports.createTest(result.getMethod().getMethodName());
		thread.set(test);// unique thread id
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		ITestListener.super.onTestSuccess(result);

		test.log(Status.PASS, "Test is passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		ITestListener.super.onTestFailure(result);

		test.log(Status.FAIL, "Test is failed");
		thread.get().fail(result.getThrowable());

		// screenshot , attached to report

		try {
			driver = (WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
		} catch (Exception e) {
			e.printStackTrace();
		}

		String filepath = "";

		try {
			filepath = getScreenshot(result.getMethod().getMethodName(), driver);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		thread.get().addScreenCaptureFromPath(filepath, filepath);

	}

	@Override
	public void onTestSkipped(ITestResult result) {
		ITestListener.super.onTestSkipped(result);
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		ITestListener.super.onTestFailedWithTimeout(result);
	}

	@Override
	public void onStart(ITestContext context) {
		ITestListener.super.onStart(context);
	}

	@Override
	public void onFinish(ITestContext context) {
		ITestListener.super.onFinish(context);
		reports.flush();
	}

}
