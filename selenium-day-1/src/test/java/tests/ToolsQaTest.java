package tests;

import base.BaseTest;
import com.github.javafaker.Faker;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import steps.toolsQa.PracticeFormPageSteps;

public class ToolsQaTest extends BaseTest {

    PracticeFormPageSteps practiceFormPageSteps;
    Faker faker;
    String firstName;
    String lastName;
    String email;
    String phoneNumber;
    String subject;
    String address;

    @BeforeMethod
    public void setupTestVariables() {
        driver.get("https://demoqa.com/automation-practice-form");
        faker = new Faker();
        practiceFormPageSteps = new PracticeFormPageSteps(driver);
        firstName = faker.name().firstName();
        lastName = faker.name().lastName();
        email = faker.internet().emailAddress();
        phoneNumber = faker.number().digits(10);
        subject = faker.harryPotter().spell();
        address = faker.address().fullAddress();
    }

    @Test(description = "Verify filling out the Tools QA Practice Form")
    public void toolsQaPracticeFormTest() {

        practiceFormPageSteps
                .fillFirstName(firstName)
                .fillLastName(lastName)
                .fillEmail(email)
                .checkRandomCheckboxes()
                .fillPhoneNumber(phoneNumber)
                .fillSubject(subject)
                .fillAddress(address)
                .selectState()
                .selectRandomOption()
                .submitButton();

        Assert.assertTrue(practiceFormPageSteps.assertInfo(firstName, lastName, email, phoneNumber, subject, address));

    }




}