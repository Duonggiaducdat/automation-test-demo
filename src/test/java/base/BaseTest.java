package base;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class BaseTest  {
    private static ThreadLocal<WebDriver> driverThread = new ThreadLocal<>();

    @BeforeMethod
    @Parameters("browser")
    public void setUp(@Optional("chrome") String browser, ITestContext context) throws MalformedURLException {
        WebDriver driver;
        Proxy proxy = new Proxy();
        proxy.setHttpProxy("proxy.hcm.fpt.vn:80");
        proxy.setSslProxy("proxy.hcm.fpt.vn:80");
//        proxy.setNoProxy("portal-sop-uat.fpt.vn,fpt.vn");
//        System.setProperty("webdriver.chrome.driver","E:\\chromedriver-win64\\chromedriver.exe");
//        DesiredCapabilities caps = new DesiredCapabilities(); Selenium 3
        switch (browser.toLowerCase()){
            case "chrome":
                ChromeOptions chromeOptions = new ChromeOptions();
                chromeOptions.setProxy(proxy);
                driver = new ChromeDriver(chromeOptions);
                break;
            case "firefox":
                FirefoxOptions firefoxOptions = new FirefoxOptions();
//                firefoxOptions.setProxy(proxy);
//                firefoxOptions.setBrowserVersion("102.0");
//                firefoxOptions.setPlatformName("LINUX");
                driver = new FirefoxDriver(firefoxOptions);
                break;
            default:
                throw new RuntimeException("Browser không hỗ trợ"+ browser);
        }
            setDriver(driver);

//        driver = new RemoteWebDriver(
//                new URL("http://seleniumhub.fpt.net/"),  // URL Grid
//                options
//        );

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//        driver.manage().window().setPosition(new Point(0,0));
//        driver.manage().window().setSize(new Dimension(1000,1100));
        driver.manage().window().maximize();
        driver.navigate().to("https://portal-sop-uat.fpt.vn/user/login/basic-auth");
        context.setAttribute("driver", getDriver());


    }
    public static WebDriver getDriver() {
        return driverThread.get();
    }
    public static void setDriver(WebDriver driver) {
        driverThread.set(driver);
    }
    @AfterMethod
    public static void close(){
        if (getDriver() != null){
            getDriver().quit();
            driverThread.remove();
        }
    }


}
