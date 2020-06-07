package utilities;

import io.qameta.allure.Attachment;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class Listeners extends CommonOperations implements ITestListener {
    public void onTestStart(ITestResult test) {
        System.out.println("--------------------  Starting Test: " + test.getName() + "  --------------------");
    }

    public void onTestSuccess(ITestResult test) {
        System.out.println("--------------------  Test: " + test.getName() + " Passed --------------------");
    }

    public void onTestFailure(ITestResult test) {
        System.out.println("--------------------  Test: " + test.getName() + " Failed --------------------");
        if (!getData("PlatformName").equalsIgnoreCase("api"))
            saveScreenshot();
    }

    public void onTestSkipped(ITestResult test) {
        System.out.println("--------------------  Skipping Test: " + test.getName() + "  --------------------");
    }

    public void onTestFailedButWithinSuccessPercentage(ITestResult test) {
        System.out.println("-----  Test: " + test.getName() + " Failed but with in success percentage -----");
    }

    public void onStart(ITestContext iTestContext) {
        System.out.println("-------------------------  Starting Execution  -------------------------");
    }

    public void onFinish(ITestContext iTestContext) {
        System.out.println("--------------------------  Ending Execution  --------------------------");
    }

    @Attachment(value = "Page Screen-Shot", type = "image/png")
    public byte[] saveScreenshot() {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
    }
}
