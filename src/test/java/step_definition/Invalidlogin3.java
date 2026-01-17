package step_definition;

import com.aventstack.extentreports.util.Assert;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Invalidlogin3 {
    public WebDriver driver;
    @Given("I am onthe homepage")
    public void iAmOntheHomepage() {
        System.setProperty("webdriver.chrome.driver","C:\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("http://www.automationpractice.pl/index.php");
    }

    @And("I click on The signin button")
    public void iClickOnTheSigninButton() {
        driver.findElement(By.linkText("Sign in")).click();
    }

    @And("I input my {string}")
    public void iInputMy(String username) {
        driver.findElement(By.name("email")).sendKeys(username);
    }

    @When("I enter my {string}")
    public void iEnterMy(String password) {
        driver.findElement(By.id("passwd")).sendKeys(password);
    }

    @And("I click on the login")
    public void iClickOnTheLogin() {
        driver.findElement(By.xpath("//*[@id=\"SubmitLogin\"]/span")).click();
    }

    @Then("I should get a correct {string}")
    public void iShouldGetACorrect(String error) {
        String expected = error;
        String actual = driver.findElement(By.xpath("//*[@id=\"center_column\"]/div[1]/ol/li")).getText();
        Assertions.assertEquals(expected, actual);
        System.out.println(actual);
        driver.quit();

    }
}
