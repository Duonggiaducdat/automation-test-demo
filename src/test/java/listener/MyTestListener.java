package listener;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;

public class MyTestListener implements ITestListener {
    @Override
    public void onStart(ITestContext contextStart){
        System.out.println(String.format("Chạy %s thành công", contextStart.getName()));

    }
    @Override
    public void onFinish(ITestContext contextFinish){
        System.out.println(String.format("Hoàn tất %s thành công", contextFinish.getName()));
    }
    @Override
    public void onTestStart(ITestResult resultStart){
        System.out.println(String.format("Chạy %s thành công" , resultStart.getName()));
    }
    @Override
    public void onTestSuccess(ITestResult resultSuccess){
        System.out.println(String.format("%s đã pass" , resultSuccess.getName()));
    }
    @Override
    public void onTestFailure (ITestResult resultFailure){
        System.out.println(String.format("%s đã failure" , resultFailure.getName()));
        try {

            WebDriver driver = (WebDriver) resultFailure.getTestContext().getAttribute("driver");
            if (driver != null) {
                File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                File dest = new File("screenshots/" + resultFailure.getName() + ".png");
                FileUtils.copyFile(screenshot, dest);
                System.out.println("Đã chụp ảnh lưu tại: " + dest.getAbsolutePath());
            }
        } catch (Exception e) {
            System.out.println("Không thể chụp ảnh: " + e.getMessage());
        }
    }


    @Override
    public void onTestSkipped (ITestResult resultSkip){
        System.out.println(String.format("%s đã bỏ qua ", resultSkip.getName()));
    }
    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result){
        System.out.println("On TestFailedButWithinSuccessPercentage: " + result.getName());
    }

}
