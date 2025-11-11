package steps.toolsQa;

import org.openqa.selenium.Alert;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import pages.toolsQa.PracticeFormPage;

import java.util.List;
import java.util.Random;

public class PracticeFormPageSteps {
    private final WebDriver driver;
    private final PracticeFormPage practiceFormPage;

    public PracticeFormPageSteps(WebDriver driver) {
        this.driver = driver;
        this.practiceFormPage = new PracticeFormPage();
    }

    public PracticeFormPageSteps fillFirstName(String firstName) {
        driver.findElement(practiceFormPage.firstName).sendKeys(firstName);
        return this;
    }

    public PracticeFormPageSteps fillLastName(String lastName) {
        driver.findElement(practiceFormPage.lastName).sendKeys(lastName);
        return this;
    }

    public PracticeFormPageSteps fillEmail(String email) {
        driver.findElement(practiceFormPage.email).sendKeys(email);
        return this;
    }

    public PracticeFormPageSteps checkRandomCheckboxes() {
        List<WebElement> checkboxes = driver.findElements(practiceFormPage.allCheckboxes);
        int randomIndex = new Random().nextInt(checkboxes.size());
        checkboxes.get(randomIndex).click();
        return this;
    }

    public PracticeFormPageSteps fillPhoneNumber(String phoneNumber) {
        driver.findElement(practiceFormPage.phoneNumber).sendKeys(phoneNumber);
        return this;
    }


    public PracticeFormPageSteps fillSubject(String subject) {
        driver.findElement(practiceFormPage.subject).sendKeys(subject);
        return this;
    }

    public PracticeFormPageSteps fillAddress(String address) {
        driver.findElement(practiceFormPage.address).sendKeys(address);
        return this;
    }

    public PracticeFormPageSteps selectState() {
        driver.findElement(practiceFormPage.selectState).click();
        return this;
    }

    public PracticeFormPageSteps selectRandomOption() {
        List<WebElement> options = driver.findElements(practiceFormPage.option);
        int randomIndex = new Random().nextInt(options.size());
        options.get(randomIndex).click();
        return this;
    }

    public PracticeFormPageSteps submitButton() {
        driver.findElement(practiceFormPage.submitButton).click();
        return this;
    }

    public Boolean assertInfo(String firstName, String lastName, String email, String phoneNumber, String subject, String address) {
        String info = driver.findElement(practiceFormPage.output).getText();
        System.out.println("info: " + info);
        return info.contains(firstName) &&
                info.contains(lastName) &&
                info.contains(email) &&
                info.contains(phoneNumber) &&
                info.contains(address);
    }

    public PracticeFormPageSteps causeAlert() {
        driver.findElement(practiceFormPage.alert).click();
        return this;
    }
    public PracticeFormPageSteps goToInputAlert() {
        driver.findElement(practiceFormPage.alertForInput).click();
        return this;
    }
    public PracticeFormPageSteps sendKeysToAlert(String name , String surname) {
        Alert alert = driver.switchTo().alert();
        alert.sendKeys(name + surname);
        alert.accept();
        return this;
    }
    public Boolean assertText(String text) {
        return driver.findElement(practiceFormPage.outputText).getText().contains(text);
    }
}
