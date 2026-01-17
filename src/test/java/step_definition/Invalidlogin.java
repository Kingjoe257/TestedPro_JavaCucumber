package step_definition;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Invalidlogin {
    public WebDriver driver;
    @Given("I am in the homepage screen")
    public void iAmInTheHomepageScreen() {
        System.setProperty("webdriver.chrome.driver","C:\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("http://www.automationpractice.pl/index.php");
    }

    @And("I click on the signin button")
    public void iClickOnTheSigninButton() {
        driver.findElement(By.linkText("Sign in")).click();
    }

    @When("I enter the valid username")
    public void iEnterTheValidUsername() {
        driver.findElement(By.name("email")).sendKeys("josephkingjoe257@gmail.com");
    }

    @And("I press the invalid password")
    public void iPressTheInvalidPassword() {
        driver.findElement(By.id("passwd")).sendKeys("kingjoe27");
    }

    @And("I enter on the signin button")
    public void iEnterOnTheSigninButton() {
    driver.findElement(By.xpath("//*[@id=\"SubmitLogin\"]/span")).click();
    }
    @Then("I should get an error message")
    public void iShouldGetAnErrorMessage() {
        String expected = "Authentication failed.";
        String actual = driver.findElement(By.xpath("//*[@id=\"center_column\"]/div[1]/ol/li")).getText();
        Assertions.assertEquals(expected, actual);
        System.out.println(actual);
        driver.quit();
    }

}
