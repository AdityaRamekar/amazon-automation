
package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
    WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
//    @FindBy(id = "login2")
    @FindBy(xpath = "//div[@id='nav-link-accountList']")
    WebElement loginButton;

    public void clickLogin() {
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
    	wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='nav-link-accountList']")));
        loginButton.click();
    }
}
