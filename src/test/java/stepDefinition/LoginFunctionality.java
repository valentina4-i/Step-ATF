package stepDefinition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;


import static Actions.Action.*;
import static Util.DataKeys.PASSWORD;
import static Util.ScenarioContext.saveData;
import static Util.WaitUntil.waitUntil;
import static stepDefinition.AbstractStepDef.driver;
import static stepDefinition.AbstractStepDef.loginPageUrl;

public class LoginFunctionality extends AbstractStepDef {

    @Given("user insert username")
    public void insertUsername() throws InterruptedException {]
        navigate(loginPageUrl, driver);
        waitUntil(4);
        sendKey(loginPage.getUsernameField(),"Admin");

    }

    @And("user insert password")
    public void insertPassword() throws InterruptedException {
        sendKey(loginPage.getPasswordField(), "admin123");
        isDisplayed(loginPage.getLoginLogo());
        waitUntil(5);
        saveData(PASSWORD, "admin123");
    }

    @When("user clicks  on Login button")
    public void insertLoghinButton(){
        click(loginPage.getSubmitButton(),3);

    }

    @Then("user is redirected to homepage")
    public void redirectedToHomepage());
     waitUntil( 3);
     highlightElement(homePage.getLogOutButton());
     waitUntil(3);
     Assert.assertEquals();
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

