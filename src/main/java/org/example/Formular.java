package org.example;


import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.*;


public class Formular {
  private WebDriver driver;

  @BeforeEach
  public void setUp() throws Exception {
    WebDriverManager.chromedriver().setup();
    driver = new ChromeDriver();
  }

  @Test
  public void testFormular()  {
    driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
    driver.manage().window().maximize();
    WebElement maleRadioButton = driver.findElement(By.xpath("//form[@id='practiceForm']/div[3]/div/div/div[2]/input"));
    WebElement femaleButton = driver.findElement(By.xpath("/html/body/main/div/div/div[2]/form/div[3]/div/div/div[2]/input"));
    driver.findElement(By.id("name")).click();
    driver.findElement(By.id("name")).sendKeys("Marina");
    driver.findElement(By.id("email")).sendKeys("email@email.com");
    //driver.findElement(By.xpath("//form[@id='practiceForm']/div[3]/div/div/div[2]/input")).click();
    maleRadioButton.click();
    femaleButton.click();

    driver.findElement(By.id("mobile")).click();
    driver.findElement(By.id("mobile")).sendKeys("1234567890");
    driver.findElement(By.id("dob")).click();
    driver.findElement(By.id("dob")).sendKeys("05-08-2026");
    String skutecniNadpis = driver.findElement(By.xpath("/html/body/main/div/div/div[2]/form/h1")).getText();
    assertEquals("Student Registration Form", skutecniNadpis);
    assertTrue(femaleButton.isSelected());
    assertFalse(maleRadioButton.isSelected(), "Zasktavatko Male je zaskrtnuto");
  }

  @AfterEach
  public void tearDown() throws Exception {
    //driver.quit();
  }
}
