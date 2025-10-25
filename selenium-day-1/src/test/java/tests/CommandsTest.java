package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import steps.DragAndDropSteps;
import steps.DynamicControlsSteps;

public class CommandsTest extends BaseTest {
    DynamicControlsSteps DynamicControlsSteps;
    DragAndDropSteps DragAndDropSteps;
    private static final String URL_DYNAMIC_CONTROLS = "http://the-internet.herokuapp.com/dynamic_controls";
    private static final String URL_DRAG_DROP = "http://the-internet.herokuapp.com/drag_and_drop";

    @BeforeMethod
    @Override
    public void setUp() {
        super.setUp();
        DynamicControlsSteps = new DynamicControlsSteps(driver);
        DragAndDropSteps = new DragAndDropSteps(driver);
    }

    @Test
    public void herokuAppButtonsAndInputs() {
        driver.navigate().to(URL_DYNAMIC_CONTROLS);

        DynamicControlsSteps
                .clickEnableButton()
                .waitForMessage(10);

        Assert.assertEquals(DynamicControlsSteps.getMessageText(), "It's enabled!");
        Assert.assertTrue(DynamicControlsSteps.isInputEnabled());
        Assert.assertEquals(DynamicControlsSteps.getButtonText(), "Disable");

        DynamicControlsSteps
                .typeInInput("Bootcamp")
                .clearInput();
    }

    @Test
    public void coordinatesTest() {
        driver.navigate().to(URL_DRAG_DROP);
        int yA = DragAndDropSteps.getColumnAY("A");
        int yB = DragAndDropSteps.getColumnAY("B");

        Assert.assertEquals(yA, yB, "Not Equal");
    }
}
