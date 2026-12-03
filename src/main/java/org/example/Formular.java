package org.example;

import org.junit.*;
import static org.junit.Assert.*;
import static org.hamcrest.CoreMatchers.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;


public class Formular {
  private WebDriver driver;

  @Before
  public void setUp() throws Exception {
    System.setProperty("webdriver.chrome.driver", "");
    driver = new ChromeDriver();
  }

  @Test
  public void testFormular()  {
    driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
    driver.findElement(By.id("name")).click();
    driver.findElement(By.id("name")).clear();
    driver.findElement(By.id("name")).sendKeys("Marina");
    driver.findElement(By.id("email")).clear();
    driver.findElement(By.id("email")).sendKeys("email@email.com");
    driver.findElement(By.xpath("//form[@id='practiceForm']/div[3]/div/div/div[2]/input")).click();
    driver.findElement(By.id("mobile")).click();
    driver.findElement(By.id("mobile")).clear();
    driver.findElement(By.id("mobile")).sendKeys("1234567890");
    driver.findElement(By.id("dob")).click();
    driver.findElement(By.id("dob")).clear();
    driver.findElement(By.id("dob")).sendKeys("2026-08-05");
  }

  @After
  public void tearDown() throws Exception {
    driver.quit();
  }
}
