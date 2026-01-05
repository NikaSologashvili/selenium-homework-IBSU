package tests;

import base.BaseTest;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import steps.DragAndDropSteps;
import steps.DynamicControlsSteps;

import static pages.data.Constants.URLs.URL_DRAG_DROP;
import static pages.data.Constants.URLs.URL_DYNAMIC_CONTROLS;

@Owner("Nika Sologashvili")
@Severity(SeverityLevel.NORMAL)
public class CommandsTest extends BaseTest {

    DynamicControlsSteps dynamicControlsSteps;
    DragAndDropSteps dragAndDropSteps;

    @BeforeMethod
    @Override
    @Step("Initialize step classes")
    public void setUp() {
        super.setUp();
        dynamicControlsSteps = new DynamicControlsSteps(driver);
        dragAndDropSteps = new DragAndDropSteps(driver);
    }

    @Test(description = "Verify enable/disable button and input behavior")
    @Description("Checks dynamic controls: enable button, input state, and message text")
    public void herokuAppButtonsAndInputs() {

        Allure.parameter("URL", URL_DYNAMIC_CONTROLS);

        driver.navigate().to(URL_DYNAMIC_CONTROLS);

        dynamicControlsSteps
                .clickEnableButton()
                .waitForMessage(10);

        Assert.assertEquals(dynamicControlsSteps.getMessageText(), "It's enabled!");
        Assert.assertTrue(dynamicControlsSteps.isInputEnabled());
        Assert.assertEquals(dynamicControlsSteps.getButtonText(), "Disable");


        dynamicControlsSteps
                .typeInInput("Bootcamp")
                .clearInput();
    }

    @Test(description = "Verify drag and drop column coordinates")
    @Description("Validates that columns A and B are aligned vertically after drag-and-drop")
    public void coordinatesTest() {

        Allure.parameter("URL", URL_DRAG_DROP);

        driver.navigate().to(URL_DRAG_DROP);

        int yA = dragAndDropSteps.getColumnAY("A");
        int yB = dragAndDropSteps.getColumnAY("B");

        Assert.assertEquals(yA, yB, "Not Equal");

    }
}
