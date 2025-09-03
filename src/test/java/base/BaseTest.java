package base;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.ITestContext;
import org.testng.annotations.*;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class BaseTest {
    private static ThreadLocal<WebDriver> driverThread = new ThreadLocal<>();

    @BeforeMethod
    @Parameters({"browser", "execution"})
    public void setUp(@Optional("chrome") String browser, @Optional("local") String execution, ITestContext context) throws MalformedURLException {
        WebDriver driver;
        Proxy proxy = new Proxy();
        proxy.setHttpProxy("proxy.hcm.fpt.vn:80");
        proxy.setSslProxy("proxy.hcm.fpt.vn:80");
        if (execution.equalsIgnoreCase("remote")) {
            switch (browser.toLowerCase()) {
                case "chrome":
                    ChromeOptions chromeOptions = new ChromeOptions();
                    chromeOptions.setProxy(proxy);
                    driver = new RemoteWebDriver(new URL("http://seleniumhub.fpt.net/"), chromeOptions);
                    break;
                case "firefox":
                    FirefoxOptions firefoxOptions = new FirefoxOptions();
                    driver = new RemoteWebDriver(new URL("http://seleniumhub.fpt.net/"), firefoxOptions);
                    break;
                default:
                    throw new RuntimeException("Browser không hỗ trợ" + browser);
            }
        } else {
            switch (browser.toLowerCase()) {
                case "chrome":
                    ChromeOptions chromeOptions = new ChromeOptions();
                    chromeOptions.setProxy(proxy);
                    driver = new ChromeDriver(chromeOptions);
                    break;
                case "firefox":
                    FirefoxOptions firefoxOptions = new FirefoxOptions();
                    driver = new FirefoxDriver(firefoxOptions);
                    break;
                default:
                    throw new RuntimeException("Browser không hỗ trợ" + browser);
            }
        }

        setDriver(driver);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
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
    public static void close() {
        if (getDriver() != null) {
            getDriver().quit();
            driverThread.remove();
        }
    }


}
