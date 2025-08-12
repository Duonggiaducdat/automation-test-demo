package page;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class LoginPageandHome {
    WebDriver driver;
    String username, password;
    Actions actions;
    WebDriverWait wait;

    public void clickIconCustomer() throws InterruptedException {
        wait.until(ExpectedConditions.presenceOfElementLocated(iconCustomer)).click();

    }


    private By iconCustomer = By.xpath("//span[@title='Quản lý khách hàng']//span[@class='anticon']");
    private By group = By.xpath("//li[@title='Nhóm']");
    private By customer = By.xpath("//li[@title='Khách hàng']");
    public void clickgroup() throws InterruptedException {
        for (int i = 0; i < 10; i++) {
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
            List<WebElement> elements = driver.findElements(group);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            if (!elements.isEmpty() && elements.get(0).isDisplayed()) {
                System.out.println("Lần:"+ i);
                wait.until(ExpectedConditions.presenceOfElementLocated(group)).click();
                break;
            }
            wait.until(ExpectedConditions.presenceOfElementLocated(iconCustomer)).click();
        }

    }
    public  void clickcustomer() throws InterruptedException {
        for (int i = 0; i < 10; i++) {
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
            List<WebElement> elements = driver.findElements(customer);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            if (!elements.isEmpty() && elements.get(0).isDisplayed()) {
                System.out.println("Lần:"+ i);
                wait.until(ExpectedConditions.presenceOfElementLocated(customer)).click();
                break;
            }
            wait.until(ExpectedConditions.presenceOfElementLocated(iconCustomer)).click();
        }
    }

    public void login(String username,String password){
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("basic_username"))).sendKeys(username);
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("basic_password"))).sendKeys(password);
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Login']"))).click();
    }
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public LoginPageandHome(WebDriver driver) {
        this.driver = driver;
        this.actions = new Actions(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public WebDriver getDriver() {
        return driver;
    }


}
