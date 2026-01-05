package tests;

import base.BaseTest;
import com.github.javafaker.Faker;
import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.data.Constants;
import steps.toolsQa.PracticeFormPageSteps;

@Owner("Nika")
@Severity(SeverityLevel.CRITICAL)
public class ToolsQaTest extends BaseTest {

    PracticeFormPageSteps practiceFormPageSteps;
    Faker faker;
    String firstName, lastName, email, phoneNumber, subject, address;

    @BeforeMethod
    public void setupTestVariables() {
        driver.get(Constants.URLs.PRACTICE_FORM);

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
    @Description("Fills the practice form with random data and validates submitted information")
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

        Assert.assertTrue(
                practiceFormPageSteps.assertInfo(
                        firstName,
                        lastName,
                        email,
                        phoneNumber,
                        subject,
                        address
                )
        );
    }
}
