package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class CommandsTest extends BaseTest {

    public static final String URL_TO_HEROKUAPP = "http://the-internet.herokuapp.com/dynamic_controls";
    public final By buttonEnable = By.xpath("//form[@id='input-example']/button");
    public final By inputToCheck = By.xpath("//form[@id='input-example']/input");
    public final By textToAssert = By.id("message");

    @Test
    public void herokuAppButtonsAndInputs() {
        driver.navigate().to(URL_TO_HEROKUAPP);

        driver.findElement(buttonEnable).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(textToAssert));
        Assert.assertEquals(driver.findElement(textToAssert).getText(), "It's enabled!");
        boolean isEnabled = driver.findElement(inputToCheck).isEnabled();

        System.out.println("Input enabled: " + isEnabled);
        System.out.println("შეყვანის ველი გააქტიურდა და ტექსტი ჩანს");

        String text = driver.findElement(buttonEnable).getText();
        System.out.println("text: " + text);
        Assert.assertEquals(text, "Disable");
        System.out.println("ღილაკის ტექსტი წარმატებით შეიცვალა");

        driver.findElement(inputToCheck).sendKeys("Bootcamp");
        driver.findElement(inputToCheck).clear();

    }


}
