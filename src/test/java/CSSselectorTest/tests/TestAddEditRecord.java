package CSSselectorTest.tests;

import CSSselectorTest.base.BaseTest;
import CSSselectorTest.enums.Field;
import CSSselectorTest.pages.PageAddRecord;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

public class TestAddEditRecord extends BaseTest {

    @Test
    public void testAddAndEditRecord() {

        driver.get("https://demoqa.com/webtables");

        PageAddRecord page = new PageAddRecord(driver);

        // KAYIT EKLEME
        page.clickAddButton();
        page.addNewRecord(
                "Ali",
                "Yılmaz",
                "ali@test.com",
                "30",
                "10000",
                "IT"
        );

        // KAYIT GÜNCELLEME (isim + yaş)
        page.clickEditRecord4();

        Map<Field, String> update = new HashMap<>();
        update.put(Field.FIRST_NAME, "AliCan");
        update.put(Field.AGE, "35");

        page.editRecord(update);

        // DOĞRULAMA
        Assert.assertTrue(driver.getPageSource().contains("AliCan"));
        Assert.assertTrue(driver.getPageSource().contains("35"));
    }
}
