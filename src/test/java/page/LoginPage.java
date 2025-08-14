package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    WebDriver driver;
    Actions actions;
    WebDriverWait wait;
    public void login(String username,String password){
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("basic_username"))).sendKeys(username);
        wait.until(ExpectedConditions.presenceOfElementLocated(By.id("basic_password"))).sendKeys(password);
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Login']"))).click();
    }
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.actions = new Actions(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

}
