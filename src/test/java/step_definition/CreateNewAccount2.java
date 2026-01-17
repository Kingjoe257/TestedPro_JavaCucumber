package step_definition;

import hooks.Hooks;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions; // <-- This is JUnit 5!
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import page.CreateNewAccount;

public class CreateNewAccount2 {

    public WebDriver driver;
    public int random;


    public CreateNewAccount2() {
        this.driver = Hooks.driver;
    }
    @Given("I enter the homepage")
    public void iEnterTheHomepage() {
        System.setProperty("webdriver.chrome.driver","C:\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("http://www.automationpractice.pl/index.php");
    }

    @And("I click on The signIn button")
    public void iClickOnTheSignInButton() {
        CreateNewAccount page = PageFactory.initElements(driver, CreateNewAccount.class);
        page.ClickonSignIn();

    }

    @And("I enter the email")
    public void iEnterTheEmail() {
        CreateNewAccount page = PageFactory.initElements(driver, CreateNewAccount.class);
        page.EnterEmail();

    }

    @When("I click on Create account")
    public void iClickOnCreateAccount() {
        CreateNewAccount page = PageFactory.initElements(driver, CreateNewAccount.class);
        page.ClickonCreateAccount();

    }

    @And("I enter all the details to create account")
    public void iEnterAllTheDetailsToCreateAccount() throws InterruptedException {
        CreateNewAccount page = PageFactory.initElements(driver, CreateNewAccount.class);
        page.MaleGender();
        page.Firstname();
        page.Lastname();
        page.Password();
        page.DateofBirthDay();
        page.DateofBirthMonth();
        page.DateofBirthYear();


    }

    @And("I click on Register")
    public void iClickOnRegister() {
        CreateNewAccount page = PageFactory.initElements(driver, CreateNewAccount.class);
        page.ClickonRegister();
    }
    @Then("I should be able to Login successfully")
    public void iShouldBeAbleToLoginSuccessfully() {
        CreateNewAccount page = PageFactory.initElements(driver, CreateNewAccount.class);
       page.ClickonLoggedinUser();
    }

}
