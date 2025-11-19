package stepDefinition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;


import static Actions.Action.*;
import static Util.HighlightElement.highlightElement;
import static Util.WaitUntil.waitUntil;

//face leatura dintre asii scrisi in  Gherkin(Loghin fuctionality.feature)  si codul de automatizare java
public class LoginFunctionality extends AbstractStepDef {

    @Given("user insert username")
    public void insertUsername() throws InterruptedException {
        navigate(loginPageUrl, driver);
        waitUntil(6);
        sendKey(loginPage.getUsernameField(),"Admin");

    }

    @And("user insert password")
    public void insertPassword() {
        sendKey(loginPage.getPasswordField(), "admin123");
    }

    @When("user clicks  on loghin button")
    public void cliksOnLoghinButton() {
        isDisplayed(loginPage.getLoginLogo());
        click(loginPage.getSubmitButton(), 3);

    }

    @Then("user is redirect to homepage")
    public void redirectToHomepage(){;
     waitUntil( 3);
     highlightElement(homePage.getDashboardSign());
     highlightElement(homePage.getLogoHomePage());
     waitUntil(3);
     Assert.assertEquals( "Dashboard", homePage.getDashboardSign().getText());
     Assert.assertTrue(homePage.getLogoHomePage().isDisplayed());
    }

    @And("user clicks on Logout button")
    public void clicksOnLogoutButton(){

    }
    @And("insert username")
    public void insertValidUsername(){

    }
    @And("insert password")
    public void insertValidPassword(){

    }
}

