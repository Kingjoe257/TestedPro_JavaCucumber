package step_definition;

import Base.TestBase;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Validlogin extends TestBase {
    //public WebDriver driver;

    //@Given("I am in the homepage")
    //public void iAmInTheHomepage() {
        //System.setProperty("webdriver.chrome.driver","C:\\chromedriver.exe");
        //driver = new ChromeDriver();
        //driver.manage().window().maximize();
        //driver.navigate().to("http://www.automationpractice.pl/index.php");
   // }

    //@And("I click on the login button")
    //public void iClickOnTheLoginButton() {
        //driver.findElement(By.linkText("Sign in")).click();
        //}

    @When("I enter my surename")
    public void iEnterMySurename() {
        driver.findElement(By.name("email")).sendKeys("josephkingjoe257@gmail.com");
    }

    @And("I enter my Smartcard number")
    public void iEnterMySmartcardNumber() {
        driver.findElement(By.id("passwd")).sendKeys("Kingjoe257");
    }

    @And("I click on the sign in button")
    public void iClickOnTheSignInButton() {
        driver.findElement(By.xpath("//*[@id=\"SubmitLogin\"]/span")).click();

    }

    @Then("I should be able to login successfully")
    public void iShouldBeAbleToLoginSuccessfully() {
        String expected = "Agbai Joseph";
        String actual = driver.findElement(By.xpath("//*[@id=\"header\"]/div[2]/div/div/nav/div[1]/a/span")).getText();
        Assertions.assertEquals(expected, actual);
        System.out.println(actual);
    }

    }


