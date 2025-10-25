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

    public int getColumnAY(String columnName) {
        if (columnName.equals("A")) {
            return driver.findElement(page.columnA).getLocation().getY();
        } else if (columnName.equals("B")) {
            return driver.findElement(page.columnB).getLocation().getY();
        }
        return 0;
    }

}
