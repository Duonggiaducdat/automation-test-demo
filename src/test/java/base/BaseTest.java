package base;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.ITestContext;
import org.testng.annotations.*;
import java.time.Duration;

public class BaseTest  {
    private static ThreadLocal<WebDriver> driverThread = new ThreadLocal<>();

    @BeforeMethod
    @Parameters("browser")
    public void setUp(@Optional("chrome") String browser, ITestContext context) {
        WebDriver driver;
        Proxy proxy = new Proxy();
        proxy.setHttpProxy("proxy.hcm.fpt.vn:80");
        proxy.setSslProxy("proxy.hcm.fpt.vn:80");
        switch (browser.toLowerCase()){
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
