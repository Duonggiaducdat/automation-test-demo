package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    WebDriver driver;
    Actions actions;
    WebDriverWait wait;
    private By userName = By.id("basic_username");
    private By passWord =By.id("basic_password");
    private By btnLogin = By.xpath("//span[text()='Login']");
    public void clickElement(By locator){
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).click();
    }
    public void sendKeysElement(By locator, String text){
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).click();
        WebElement element =  wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        element.sendKeys(text);
    }
    public void login(String username,String password){
        sendKeysElement(userName,username);
        sendKeysElement(passWord,password);
        clickElement(btnLogin);
    }
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.actions = new Actions(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

}
