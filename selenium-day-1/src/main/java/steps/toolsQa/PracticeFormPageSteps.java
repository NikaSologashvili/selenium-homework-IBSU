package steps.toolsQa;

import org.openqa.selenium.WebDriver;

public class PracticeFormPageSteps {

    private final WebDriver driver;
    private final PracticeFormPage practiceFormPage;

    public PracticeFormPageSteps(WebDriver driver) {
        this.driver = driver;
        this.practiceFormPage = new PracticeFormPage();
    }

    @Step("Fill first name: {firstName}")
    public PracticeFormPageSteps fillFirstName(String firstName) {
        driver.findElement(practiceFormPage.firstName).sendKeys(firstName);
        return this;
    }

    @Step("Fill last name: {lastName}")
    public PracticeFormPageSteps fillLastName(String lastName) {
        driver.findElement(practiceFormPage.lastName).sendKeys(lastName);
        return this;
    }

    @Step("Fill email: {email}")
    public PracticeFormPageSteps fillEmail(String email) {
        driver.findElement(practiceFormPage.email).sendKeys(email);
        return this;
    }

    @Step("Select a random checkbox")
    public PracticeFormPageSteps checkRandomCheckboxes() {
        List<WebElement> checkboxes = driver.findElements(practiceFormPage.allCheckboxes);
        int randomIndex = new Random().nextInt(checkboxes.size());
        checkboxes.get(randomIndex).click();
        return this;
    }

    @Step("Fill phone number: {phoneNumber}")
    public PracticeFormPageSteps fillPhoneNumber(String phoneNumber) {
        driver.findElement(practiceFormPage.phoneNumber).sendKeys(phoneNumber);
        return this;
    }

    @Step("Fill subject: {subject}")
    public PracticeFormPageSteps fillSubject(String subject) {
        driver.findElement(practiceFormPage.subject).sendKeys(subject);
        return this;
    }

    @Step("Fill address: {address}")
    public PracticeFormPageSteps fillAddress(String address) {
        driver.findElement(practiceFormPage.address).sendKeys(address);
        return this;
    }

    @Step("Open state dropdown")
    public PracticeFormPageSteps selectState() {
        driver.findElement(practiceFormPage.selectState).click();
        return this;
    }

    @Step("Select random state option")
    public PracticeFormPageSteps selectRandomOption() {
        List<WebElement> options = driver.findElements(practiceFormPage.option);
        int randomIndex = new Random().nextInt(options.size());
        options.get(randomIndex).click();
        return this;
    }

    @Step("Submit the practice form")
    public PracticeFormPageSteps submitButton() {
        driver.findElement(practiceFormPage.submitButton).click();
        return this;
    }

    @Step("Verify submitted information is displayed correctly")
    public Boolean assertInfo(String firstName,
                              String lastName,
                              String email,
                              String phoneNumber,
                              String subject,
                              String address) {

        String info = driver.findElement(practiceFormPage.output).getText();

        return info.contains(firstName)
                && info.contains(lastName)
                && info.contains(email)
                && info.contains(phoneNumber)
                && info.contains(address);
    }

    /* ---------- ALERT STEPS ---------- */

    @Step("Click alert button")
    public PracticeFormPageSteps causeAlert() {
        driver.findElement(practiceFormPage.alert).click();
        return this;
    }

    @Step("Navigate to input alert")
    public PracticeFormPageSteps goToInputAlert() {
        driver.findElement(practiceFormPage.alertForInput).click();
        return this;
    }

    @Step("Enter name: {name} and surname: {surname} into alert")
    public PracticeFormPageSteps sendKeysToAlert(String name, String surname) {
        Alert alert = driver.switchTo().alert();
        alert.sendKeys(name + surname);
        alert.accept();
        return this;
    }

    @Step("Verify alert result contains text: {text}")
    public Boolean assertText(String text) {
        return driver.findElement(practiceFormPage.outputText)
                .getText()
                .contains(text);
    }
}
