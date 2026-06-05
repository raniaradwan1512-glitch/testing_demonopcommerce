package listeners;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Field;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {

        System.out.println("Test Failed: " + result.getName());

        WebDriver driver = getDriverFromTest(result);

        if (driver != null) {
            takeScreenshot(driver, result.getName());
        }
    }

    // Get driver using reflection (NO BaseTest changes)
    private WebDriver getDriverFromTest(ITestResult result) {
        try {
            Object testClass = result.getInstance(); // current test object

            Field driverField = testClass.getClass().getSuperclass().getDeclaredField("driver");
            driverField.setAccessible(true);

            return (WebDriver) driverField.get(testClass);

        } catch (Exception e) {
            System.out.println("Could not access driver via reflection");
            e.printStackTrace();
            return null;
        }
    }

    // Screenshot logic
    private void takeScreenshot(WebDriver driver, String testName) {

        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        String path = System.getProperty("user.dir")
                + "/test-output/screenshots/"
                + testName + ".png";

        File dest = new File(path);

        try {
            dest.getParentFile().mkdirs();

            FileOutputStream fos = new FileOutputStream(dest);
            fos.write(java.nio.file.Files.readAllBytes(src.toPath()));
            fos.close();

            System.out.println("Screenshot saved: " + path);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("Test Started: " + result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("Test Passed: " + result.getName());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("Test Skipped: " + result.getName());
    }

    @Override
    public void onStart(ITestContext context) {
        System.out.println("Test Suite Started");
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("Test Suite Finished");
    }
}