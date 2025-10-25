package steps;

import org.openqa.selenium.WebDriver;
import pages.DragAndDropPage;

public class DragAndDropSteps {

    private WebDriver driver;
    private DragAndDropPage page;

    public DragAndDropSteps(WebDriver driver) {
        this.driver = driver;
        this.page = new DragAndDropPage();
    }

    public int getColumnAY() {
        return driver.findElement(page.columnA).getLocation().getY();
    }

    public int getColumnBY() {
        return driver.findElement(page.columnB).getLocation().getY();
    }
}
