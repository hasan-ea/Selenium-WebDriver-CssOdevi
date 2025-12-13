package CSSselectorTest.pages;

import CSSselectorTest.enums.Field;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import java.util.Map;

/**
 * Kayıt ekleme ve düzenleme işlemleri için Page sınıfı.
 */
public class PageAddRecord extends BasePage {

    // ===== CSS SELECTOR'LER =====

    private final By ButtonAdd = By.cssSelector("#addNewRecordButton");
    private final By BoxFirstName = By.cssSelector("#firstName");
    private final By BoxLastName = By.cssSelector("#lastName");
    private final By BoxEmail = By.cssSelector("#userEmail");
    private final By BoxAge = By.cssSelector("#age");
    private final By BoxSalary = By.cssSelector("#salary");
    private final By BoxDepartment = By.cssSelector("#department");
    private final By ButtonSubmit = By.cssSelector("#submit");
    private final By ButtonEditRecord4 = By.cssSelector("span[id='edit-record-4'] svg path");

    public PageAddRecord(WebDriver driver) {
        super(driver);
    }

    /* ================= ADD ================= */

    // Add butonuna tıklar
    public void clickAddButton() {
        click(ButtonAdd);
    }

    // Yeni kayıt ekleme işlemi
    public void addNewRecord(String firstName,
                             String lastName,
                             String email,
                             String age,
                             String salary,
                             String department) {

        type(BoxFirstName, firstName);
        type(BoxLastName, lastName);
        type(BoxEmail, email);
        type(BoxAge, age);
        type(BoxSalary, salary);
        type(BoxDepartment, department);

        click(ButtonSubmit);
    }

    /* ================= Edit Button ================= */

    // Son eklenen kaydın edit butonuna tıklar
    public void clickEditRecord4() {
        waitSeconds(1);
        scrollDown();
        waitSeconds(1);
        click(ButtonEditRecord4);
    }

    /* ================= Esnek Edit ================= */

    // Gönderilen alanlara göre kayıt günceller
    public void editRecord(Map<Field, String> updates) {

        for (Map.Entry<Field, String> entry : updates.entrySet()) {

            Field field = entry.getKey();
            String value = entry.getValue();

            clearAndType(getLocator(field), value);
        }

        click(ButtonSubmit);
    }


    /* ================= LOCATOR MAP ================= */

    // Field enum değerine göre ilgili input alanını döndürür
    private By getLocator(Field field) {
        switch (field) {
            case FIRST_NAME: return BoxFirstName;
            case LAST_NAME: return BoxLastName;
            case EMAIL: return BoxEmail;
            case AGE: return BoxAge;
            case SALARY: return BoxSalary;
            case DEPARTMENT: return BoxDepartment;
            default:
                throw new IllegalArgumentException("Desteklenmeyen alan: " + field);
        }
    }
}
