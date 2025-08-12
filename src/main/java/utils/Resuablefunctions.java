package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public abstract class Resuablefunctions {
    protected WebDriver driver;

    public Resuablefunctions(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void fillTextField(WebElement element, String value) {
        if (value != null && !value.isEmpty()) {
            element.clear();
            element.sendKeys(value);
        }
    }

    public void selectDropdownByValue(WebElement dropdownElement, String value) {
        if (value != null && !value.isEmpty()) {
            Select select = new Select(dropdownElement);
            select.selectByValue(value);
        }
    }

    public void selectDropdownByVisibleText(WebElement dropdownElement, String text) {
        if (text != null && !text.isEmpty()) {
            Select select = new Select(dropdownElement);
            select.selectByVisibleText(text);
        }
    }

    public void clickRadioButton(WebElement radioButton) {
        if (!radioButton.isSelected()) {
            radioButton.click();
        }
    }

    public void setSliderValue(WebElement sliderElement, int value) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].value = arguments[1];", sliderElement, value);
        js.executeScript("arguments[0].dispatchEvent(new Event('input'));", sliderElement);
    }

    public void clickElement(WebElement element) {
        element.click();
    }

    public String getConfirmationOutputText() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.presenceOfElementLocated(By.id("output1")));
            return driver.findElement(By.id("output1")).getText().trim();
        } catch (Exception e) {
            System.out.println("Warning: #output1 not found or timeout: " + e.getMessage());
            return "";
        }
    }
}