package step_definition;

import Base.TestBase;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import org.openqa.selenium.support.PageFactory;
import page.CreateNewAccount;

import java.io.IOException;


public class common extends TestBase {

    @Before
    public void setUp() throws IOException {
        initialize();

    }
    @Given("I launch the homepage")
    public void iLaunchTheHomepage() {
        driver.manage().deleteAllCookies();
        driver.get(CONFIG.getProperty("URL"));
        driver.manage().window().maximize();
    }

    @And("I enter Signin")
    public void iEnterSignin() {
        CreateNewAccount page = PageFactory.initElements(driver, CreateNewAccount.class);
        page.ClickonSignIn();
    }
}
