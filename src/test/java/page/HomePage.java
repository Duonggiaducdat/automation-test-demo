package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class HomePage {
    WebDriver driver;
    Actions actions;
    WebDriverWait wait;
    private By iconCustomer = By.xpath("//span[@title='Quản lý khách hàng']//span[@class='anticon']");
    private By group = By.xpath("//li[@title='Nhóm']");
    private By customer = By.xpath("//li[@title='Khách hàng']");
    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.actions = new Actions(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickElement(By locator){
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).click();
    }
    public void sendKeysElement(By locator, String text){
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).click();
        WebElement element =  wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        element.sendKeys(text);
    }
    public void wait(By locator){
        wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }
    public void clickIconCustomer() {
        clickElement(iconCustomer);

    }
    public void clickGroup(){
        for (int i = 0; i < 10; i++) {
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
            List<WebElement> elements = driver.findElements(group);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            if (!elements.isEmpty() && elements.get(0).isDisplayed()) {
                System.out.println("Lần:"+ i);
                clickElement(group);
                break;
            }
            clickElement(iconCustomer);
        }

    }
    public  void clickCustomer() {
        for (int i = 0; i < 10; i++) {
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
            List<WebElement> elements = driver.findElements(customer);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            if (!elements.isEmpty() && elements.get(0).isDisplayed()) {
                System.out.println("Lần:"+ i);
                clickElement(customer);
                break;
            }
            clickElement(iconCustomer);
        }
    }
}
