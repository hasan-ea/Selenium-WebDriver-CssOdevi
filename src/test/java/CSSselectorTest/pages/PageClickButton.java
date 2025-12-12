package CSSselectorTest.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PageClickButton extends BasePage {

    By buttonsMenu = By.cssSelector("li#item-4");
    By clickMeBtn  = By.cssSelector("button.btn-primary:not(#doubleClickBtn):not(#rightClickBtn)");
    By resultText  = By.id("dynamicClickMessage");

    public PageClickButton(WebDriver driver) {
        super(driver);
    }

    public void openButtons() {
        click(buttonsMenu);
    }

    public void clickMeButton() {
        click(clickMeBtn);
    }

    public String getResultText() {
        return getText(resultText);
    }
}
