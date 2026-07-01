import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestCases {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.get("https://demoqa.com/automation-practice-form");
        driver.manage().window().maximize();

        String actualTitle = driver.getTitle();
        System.out.println("Actual Title: " + actualTitle);

        if(actualTitle.toLowerCase().contains("demo")) {
            System.out.println("Test Passed: Title is correct");
        } else {
            System.out.println("Test Failed: Title is incorrect");
        }

        driver.findElement(By.id("firstName")).sendKeys("Shavili");
        driver.findElement(By.id("lastName")).sendKeys("Sharma");
        driver.findElement(By.id("userEmail")).sendKeys("shavili@gmail.com");
        driver.findElement(By.xpath("//label[text()='Female']")).click();
        driver.findElement(By.id("userNumber")).sendKeys("9876543210");

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,500)");

        Thread.sleep(2000);

        js.executeScript("document.getElementById('submit').click();");

        Thread.sleep(2000);

        String popupText = driver.findElement(By.id("example-modal-sizes-title-lg")).getText();
        System.out.println("Popup Text: " + popupText);

        if(popupText.equalsIgnoreCase("Thanks for submitting the form")) {
            System.out.println("Test Passed: Form submitted successfully");
        } else {
            System.out.println("Test Failed: Form submission failed");
        }

        Thread.sleep(3000);
        driver.quit();
    }
}