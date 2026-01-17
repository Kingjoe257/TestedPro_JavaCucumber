package step_definition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Invalidlogin2 {
    public WebDriver driver;
    @Given("I am on the homepage")
    public void iAmOnTheHomepage() {
        System.setProperty("webdriver.chrome.driver","C:\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("http://www.automationpractice.pl/index.php");
    }

    @And("I press on the signin button")
    public void iPressOnTheSigninButton() {
        driver.findElement(By.linkText("Sign in")).click();
    }

    @And("I enter the wrong username")
    public void iEnterTheWrongUsername() {
        driver.findElement(By.name("email")).sendKeys("josephkijoe257@gmail.com");
    }

    @When("I enter a valid password")
    public void iEnterAValidPassword() {
        driver.findElement(By.id("passwd")).sendKeys("Kingjoe257");
    }

    @And("i enter the login button")
    public void iEnterTheLoginButton() {
        driver.findElement(By.xpath("//*[@id=\"SubmitLogin\"]/span")).click();
    }

    @Then("I should see an error message")
    public void iShouldSeeAnErrorMessage() {
        String expected = "Authentication failed.";
        String actual = driver.findElement(By.xpath("//*[@id=\"center_column\"]/div[1]/ol/li")).getText();
        Assertions.assertEquals(expected, actual);
        System.out.println(actual);
        driver.quit();
    }
}
