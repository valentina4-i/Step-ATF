package Page;

import lombok.Getter;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

@Getter
public class LoginPage extends AbstractPage {
    @FindBy(name = "username")
    private WebElement usernameField;

    @FindBy(name = "password")
    private WebElement passwordField;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement submitButton;

    @FindBy(xpath = "//p[text()='Time at work']")
    private WebElement timeAtWorkText;

    @FindBy(xpath = "//p[text()='Invalid credentials']")
    private WebElement invalidCredentials;

    @FindBy(xpath = "//h5[@class='oxd-text--h5 orangehrem-login-title']")
    private WebElement loginLogo;

    @FindBy(xpath ="//div[@class='orangehrem-login-footer-sm']//a[]")
    private WebElement fbLink;

    @FindBy(xpath ="//input[@type='text' and @name='email']")
    private WebElement fbEmail;

    public LoginPage(WebDriver driver) {
        super(driver);
    }
}
