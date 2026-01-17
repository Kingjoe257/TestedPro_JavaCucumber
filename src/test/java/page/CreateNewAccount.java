package page;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.Select;

import java.time.LocalDate;

public class CreateNewAccount {

    //Declare your locator

    @FindBy (how = How.LINK_TEXT, using = "Sign in")
    public WebElement signInLink;

    @FindBy (how = How.ID_OR_NAME, using = "email_create")
    public WebElement CreateAccountEmail;

    @FindBy (how = How.XPATH, using = "//*[@id=\"SubmitCreate\"]/span")
    public WebElement CreateAccountbutton;

    @FindBy (how = How.NAME, using = "id_gender")
    public WebElement malegender;

    @FindBy (how = How.ID_OR_NAME, using = "customer_firstname")
    public WebElement FirstName;

    @FindBy (how = How.NAME, using = "customer_lastname")
    public WebElement LastName;

    @FindBy (how = How.ID_OR_NAME, using = "passwd")
    public WebElement Password;


    @FindBy (how = How.ID_OR_NAME, using = "days")
    public WebElement DOBday;


    @FindBy (how = How.ID_OR_NAME, using = "months")
    public WebElement DOBmonth;

    @FindBy (how = How.ID_OR_NAME, using = "years")
    public WebElement DOByear;

    @FindBy (how = How.XPATH, using = "//*[@id=\"submitAccount\"]/span")
    public WebElement Registerbutton;

    @FindBy (how = How.XPATH, using = "//*[@id=\"header\"]/div[2]/div/div/nav/div[1]/a/span")
    public WebElement LoggedinUser;


    //Declare the method

   public int random;
    public void ClickonSignIn() {
        signInLink.click();
    }

    public void EnterEmail() {
        random = 100 + (int)(Math.random() * 100);
        CreateAccountEmail.sendKeys("martinhendson001"+random+"@gmail.com");
    }

    public void ClickonCreateAccount() {
        CreateAccountbutton.click();
    }

    public void MaleGender() throws InterruptedException {
        Thread.sleep(6000);
        malegender.click();
    }

    public void Firstname() throws InterruptedException {
        Thread.sleep(6000);
        FirstName.sendKeys("David");
    }
    public void Lastname() {
        LastName.sendKeys("Kingsley");
    }

         public void Password() {
            Password.sendKeys("Kingsley001");
    }

    public void DateofBirthDay() {
        Select day = new Select(DOBday);
        day.selectByIndex(12);
    }
    public void DateofBirthMonth() {
        Select month = new Select(DOBmonth);
        month.selectByValue("8");
    }
    public void DateofBirthYear() {
        Select year = new Select(DOByear);
        year.selectByValue("1900");
    }



    public void ClickonRegister() {
        Registerbutton.click();
    }

    public void  ClickonLoggedinUser() {
        String Expected = "David Kingsley";
          String Actual = LoggedinUser.getText();
        Assertions.assertEquals(Expected, Actual);
        System.out.println(Actual);

    }


}
