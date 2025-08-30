package demo;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;

import java.util.logging.Level;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;


public class TestCases {
    ChromeDriver driver;

    public TestCases() {
        System.out.println("Constructor: TestCases");

        WebDriverManager.chromedriver().timeout(30).setup();
        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        // Set log level and type
        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);

        // Set path for log file
        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "chromedriver.log");

        driver = new ChromeDriver(options);

        // Set browser to maximize and wait
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

    }

    public void endTest() {
        System.out.println("End Test: TestCases");
        driver.close();
        driver.quit();

    }


    public void testCase01() {
        System.out.println("Start Test case: testCase01");
        driver.get("https://leetcode.com/");
        String url = driver.getCurrentUrl();
        if (url.contains("leetcode")) {
            System.out.println("Url contains leetcode");
        } else {
            System.out.println("Url donot contains leetcode");
        }
        System.out.println("End Test case: testCase01");
    }

    public void testCase02() {
        System.out.println("Start Test case: testCase02");
        WebElement viewQuestions = driver.findElement(By.xpath("//p[text()='View Questions ']"));
        viewQuestions.click();
        String url = driver.getCurrentUrl();
        if (url.contains("problemset")) {
            System.out.println("Url contains problemset");
        } else {
            System.out.println("Url donot contains problemset");
        }
        FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver)
                .withTimeout(Duration.ofSeconds(30))
                .pollingEvery(Duration.ofMillis(5))
                .ignoring(Exception.class);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@href='/problems/two-sum']")));
        List<WebElement> problemSums = driver.findElements(By.xpath("//div[@role='row'][1]/following-sibling::div[@role='row'][position() <= 5]"));
        for (WebElement problemSum : problemSums) {
            System.out.println(problemSum.getText());
        }

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,350)", "");

        for (int i = 0; i < 5; i++) {
            problemSums = driver.findElements(By.xpath("//div[@role='row'][1]/following-sibling::div[@role='row'][position() <= 5]"));
            WebElement problemSum = problemSums.get(i);
            problemSum.click();

            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Submit']")));
            String title = driver.getTitle();
            System.out.println("-> "+title);
            driver.navigate().back();

            wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//div[@role='row']")));
        }
        System.out.println("End Test case: testCase02");

    }

    public void testCase03() {
        System.out.println("Start Test case: testCase03");
        driver.get("https://leetcode.com/problemset/");
        FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver)
                .withTimeout(Duration.ofSeconds(30))
                .pollingEvery(Duration.ofMillis(5))
                .ignoring(Exception.class);
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@role='row'][2]")));
        WebElement firstProblem = driver.findElement(By.xpath("//div[@role='row'][2]"));
        firstProblem.click();
        System.out.println(driver.getCurrentUrl());
        wait.until(ExpectedConditions.urlContains("two-sum"));

       // wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Submit']")));
        String url = driver.getCurrentUrl();
        if (url.contains("two-sum")) {
            System.out.println("Url contains two-sum");
        } else {
            System.out.println("Url do not contains two-sum");
        }
        System.out.println("End Test case: testCase03");
    }

    public void testCase04() {
        System.out.println("Start Test case: testCase04");
        WebElement Submissions = driver.findElement(By.xpath("//div[@id='submissions_tab']"));
        Submissions.click();
        FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver)
                .withTimeout(Duration.ofSeconds(30))
                .pollingEvery(Duration.ofMillis(5))
                .ignoring(Exception.class);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='Register or Sign In']")));
        WebElement registerOrSignInButton = driver.findElement(By.xpath("//a[text()='Register or Sign In']"));
        if (registerOrSignInButton.isDisplayed() && registerOrSignInButton.getText().contains("Register or Sign In")) {
            System.out.println("Register or Sign in Button is displayed");
        } else{
            System.out.println("Register or Sign in Button is not displayed");
        }

        System.out.println("End Test case: testCase04");
    }
}


