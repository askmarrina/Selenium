
package org.example;

import io.cucumber.java.Before;
import io.cucumber.java.After;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.*;

public class FormularBDD {

    private WebDriver driver;

    private WebElement maleRadioButton;
    private WebElement femaleRadioButton;

    @Before
    public void setUp() throws Exception {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
    }


    @Given("Uzivatel je na strance s formularem")
    public void uzivatelJeNaStranceSFormularem() {
        driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
        driver.manage().window().maximize();
    }

    @When("Uzivatel klikne na radiobutton male")
    public void uzivatelKlikneNaRadiobuttonMale() {
        maleRadioButton = driver.findElement(By.xpath("//form[@id='practiceForm']/div[3]/div/div/div[2]/input"));
        maleRadioButton.click();

    }

    @When("Uzivatel klikne na radiobutton female")
    public void uzivatelKlikneNaRadiobuttonFemale() {
        femaleRadioButton = driver.findElement(By.xpath("/html/body/main/div/div/div[2]/form/div[3]/div/div/div[2]/input"));
        femaleRadioButton.click();

    }

    @Then("Uzivatel vidi zaskrtnuto female")
    public void uzivatelVidiZaskrtnutoFemale() {
        assertTrue(femaleRadioButton.isSelected());

    }

    @Then("Uzivatel vidi odskrtnuto male")
    public void uzivatelVidiOdskrtnutoMale() {

        assertFalse(maleRadioButton.isSelected(), "Zasktavatko Male je zaskrtnuto");

    }
}
