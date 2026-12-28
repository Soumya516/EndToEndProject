package com.reusabilityFunctions;

import java.io.File;
import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.*;

import com.base.baseClass;


import io.cucumber.java.Scenario;

public class reusableMethods extends baseClass {

    Actions action;

    public reusableMethods(WebDriver driver) {
        this.driver = driver;
    }

    // Launch Application
    public void launchApplication(String url) {
        try {
            driver.get(url);
        } catch (Exception e) {
            System.out.println("Unable to launch application.");
        }
    }

    // Maximize Window
    public void maximizeWindow() {
        try {
            driver.manage().window().maximize();
        } catch (Exception e) {
            System.out.println("Unable to maximize browser.");
        }
    }

    // Close Browser
    public void closeBrowser() {
        try {
            driver.quit();
            System.out.println("Browser Closed Successfully");
        } catch (Exception e) {
            System.out.println("Unable to close browser.");
        }
    }

    // Enter Value
    public void enterValue(WebElement element, String value) {
        try {
            element.clear();
            element.sendKeys(value);
        } catch (Exception e) {
            System.out.println("Unable to enter value.");
        }
    }

    // Click
    public void click(WebElement element) {
        try {
            element.click();
        } catch (Exception e) {
            System.out.println("Unable to click element.");
        }
    }

    // Get Text
    public String getText(WebElement element) {
        try {
            return element.getText();
        } catch (Exception e) {
            System.out.println("Unable to get text.");
            return "";
        }
    }

    // Get Title
    public String getTitle() {
        try {
            return driver.getTitle();
        } catch (Exception e) {
            System.out.println("Unable to get page title.");
            return "";
        }
    }

    // Get Current URL
    public String getCurrentUrl() {
        try {
            return driver.getCurrentUrl();
        } catch (Exception e) {
            System.out.println("Unable to get current URL.");
            return "";
        }
    }

    // Verify URL
    public boolean verifyURL(String expectedUrl) {
        try {
            return driver.getCurrentUrl().equals(expectedUrl);
        } catch (Exception e) {
            System.out.println("URL verification failed.");
            return false;
        }
    }

    // Verify Title
    public boolean verifyTitle(String expectedTitle) {
        try {
            return driver.getTitle().equals(expectedTitle);
        } catch (Exception e) {
            System.out.println("Title verification failed.");
            return false;
        }
    }

    // Displayed
    public boolean isDisplayed(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (Exception e) {
            System.out.println("Element not displayed.");
            return false;
        }
    }

    // Enabled
    public boolean isEnabled(WebElement element) {
        try {
            return element.isEnabled();
        } catch (Exception e) {
            System.out.println("Element not enabled.");
            return false;
        }
    }

    // Selected
    public boolean isSelected(WebElement element) {
        try {
            return element.isSelected();
        } catch (Exception e) {
            System.out.println("Element not selected.");
            return false;
        }
    }

    // Wait
    public void waitForVisibility(WebElement element) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOf(element));
        } catch (Exception e) {
            System.out.println("Element is not visible.");
        }
    }

    // Dropdown by Visible Text
    public void selectByVisibleText(WebElement element, String text) {
        try {
            Select select = new Select(element);
            select.selectByVisibleText(text);
        } catch (Exception e) {
            System.out.println("Unable to select dropdown value.");
        }
    }

    // Mouse Hover
    public void mouseHover(WebElement element) {
        try {
            action = new Actions(driver);
            action.moveToElement(element).perform();
        } catch (Exception e) {
            System.out.println("Mouse hover failed.");
        }
    }

    // Double Click
    public void doubleClick(WebElement element) {
        try {
            action = new Actions(driver);
            action.doubleClick(element).perform();
        } catch (Exception e) {
            System.out.println("Double click failed.");
        }
    }

    // Right Click
    public void rightClick(WebElement element) {
        try {
            action = new Actions(driver);
            action.contextClick(element).perform();
        } catch (Exception e) {
            System.out.println("Right click failed.");
        }
    }

    // Scroll
    public void scrollIntoView(WebElement element) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView(true)", element);
        } catch (Exception e) {
            System.out.println("Unable to scroll.");
        }
    }

    // Highlight
    public void highlight(WebElement element) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].style.border='3px solid red'", element);
        } catch (Exception e) {
            System.out.println("Unable to highlight element.");
        }
    }

    // Screenshot
    public void captureScreenshot(String path) {
        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File src = ts.getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(src, new File(path));
        } catch (Exception e) {
            System.out.println("Unable to capture screenshot.");
        }
    }

    // Attach Screenshot
    public void attachScreenshot(Scenario scenario) {
        try {
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "Screenshot");
        } catch (Exception e) {
            System.out.println("Unable to attach screenshot.");
        }
    }

    // Window Handling
    public void switchWindow() {
        try {
            String parent = driver.getWindowHandle();

            Set<String> windows = driver.getWindowHandles();

            for (String child : windows) {
                if (!child.equals(parent)) {
                    driver.switchTo().window(child);
                }
            }
        } catch (Exception e) {
            System.out.println("Window switching failed.");
        }
    }

    // Refresh
    public void refresh() {
        try {
            driver.navigate().refresh();
        } catch (Exception e) {
            System.out.println("Unable to refresh page.");
        }
    }

    // Back
    public void back() {
        try {
            driver.navigate().back();
        } catch (Exception e) {
            System.out.println("Unable to navigate back.");
        }
    }

    // Forward
    public void forward() {
        try {
            driver.navigate().forward();
        } catch (Exception e) {
            System.out.println("Unable to navigate forward.");
        }
    }

    // Print Multiple Text
    public void printTexts(List<WebElement> elements) {
        try {
            for (WebElement element : elements) {
                System.out.println(element.getText());
            }
        } catch (Exception e) {
            System.out.println("Unable to print element text.");
        }
    }
}