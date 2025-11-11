package core;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class ApiTestListener implements ITestListener {
    private static final Logger log = LogManager.getLogger(ApiTestListener.class);

    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> testThread = new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {
        ExtentSparkReporter reporter = new ExtentSparkReporter("./reports/api-test-report.html");
        reporter.config().setReportName("API Automation Report");
        reporter.config().setDocumentTitle("Extent Report - ReqRes API");

        extent = new ExtentReports();
        extent.attachReporter(reporter);
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest test = extent.createTest(result.getMethod().getMethodName());
        testThread.set(test);
        log.info("🧪 Starting test: {}", result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        testThread.get().pass("✅ Test passed");
        log.info("✅ Test passed: {}", result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String testName = result.getName();
        log.error("❌ Test failed: {}", testName);

        // Simpan response/error log ke file
        String logDir = System.getProperty("user.dir") + "/reports/logs/";
        new File(logDir).mkdirs();

        try (FileWriter file = new FileWriter(logDir + testName + "_error.txt")) {
            file.write("Test failed: " + testName + "\n");
            if (result.getThrowable() != null) {
                file.write("Error: " + result.getThrowable().getMessage());
            }
        } catch (IOException e) {
            log.error("Failed to save API error log", e);
        }

        // Tambahkan ke report Extent
        testThread.get().fail("❌ Test Failed: " + result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        testThread.get().skip("⚠️ Test skipped");
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
        log.info("📊 Report generated: ./reports/api-test-report.html");
    }

    public static ExtentTest getTest() {
        return testThread.get();
    }
}
