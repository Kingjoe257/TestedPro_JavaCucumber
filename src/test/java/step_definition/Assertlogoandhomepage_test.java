package step_definition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assertlogoandhomepage_test {

    public static WebDriver driver;

    @Given("I launch a browser")
    public void i_launch_a_browser() {
        System.setProperty("webdriver.chrome.driver","C:\\chromedriver.exe");
        driver = new ChromeDriver();

    }

    @Given("I enter application url")
    public void i_enter_application_url() {
        driver.navigate().to("https://www.jumia.com.ng/");

    }

    @When("I wait for 5 seconds")
    public void i_wait_for_5_seconds() throws InterruptedException {
        Thread.sleep(5000);
    }

    @Then("I should see application logo and account button")
    public void i_should_see_application_logo_and_account_button() {
        driver.findElement(By.className("header")).isDisplayed();
        driver.findElement(By.className("-elli")).isDisplayed();
        driver.quit();
    }
}

