package CSSselectorTest.tests;


import CSSselectorTest.base.BaseTest;
import CSSselectorTest.pages.PageClickButton;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestClickButton extends BaseTest {

    @Test
    public void testClickButton() {

        driver.get("https://demoqa.com/elements");

        PageClickButton page = new PageClickButton(driver);
        page.openButtons();
        page.scrollDown();
        page.waitSeconds(1);
        page.clickMeButton();

        Assert.assertEquals(
                page.getResultText(),
                "You have done a dynamic click"
        );
    }


}
