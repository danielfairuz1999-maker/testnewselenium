package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.time.Duration;

public class testingsatu {
    private WebDriver driver;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://dev.fast-fe.nawnest.my.id/sign-in");
        Reporter.log("Browser dibuka dan halaman login berhasil dimuat", true);
    }

    @Test
    public void testLoginPositive() {
        Reporter.log("TC01 - Login berhasil dengan email & password valid", true);

        driver.findElement(By.id("email")).clear();
        driver.findElement(By.id("password")).clear();

        driver.findElement(By.id("email")).sendKeys("agung.raharjo@nawatech.co");
        driver.findElement(By.id("password")).sendKeys("Admin123!");
        driver.findElement(By.xpath("//button[contains(., 'Sign In')]")).click();

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.urlContains("/dashboard"));

        Assert.assertTrue(
                driver.getCurrentUrl().contains("/dashboard"),
                "Login gagal karena tidak masuk ke maps."
        );

        Reporter.log("✅ TC01 BERHASIL: Login sukses dan masuk ke halaman dashboard", true);

        driver.navigate().to("https://dev.fast-fe.nawnest.my.id/sign-in");
    }

    @Test
    public void testLoginEmptyEmail() {
        Reporter.log("TC02 - Login gagal karena email kosong", true);

        driver.findElement(By.id("email")).clear();
        driver.findElement(By.id("password")).clear();

        driver.findElement(By.id("password")).sendKeys("123456");
        driver.findElement(By.xpath("//button[contains(., 'Sign In')]")).click();

        WebElement errorMsg = driver.findElement(
                By.xpath("//p[contains(text(), 'Email must be filled.')]")
        );

        Assert.assertEquals(errorMsg.getText().trim(), "Email must be filled.");

        Reporter.log("✅ TC02 BERHASIL: Validasi email kosong muncul dengan benar", true);
    }

    @Test
    public void testLoginEmptyPassword() {
        Reporter.log("TC03 - Login gagal karena password kosong", true);

        driver.findElement(By.id("email")).clear();
        driver.findElement(By.id("password")).clear();

        driver.findElement(By.id("email")).sendKeys("test@example.com");
        driver.findElement(By.xpath("//button[contains(., 'Sign In')]")).click();

        WebElement errorMsg = driver.findElement(
                By.xpath("//p[contains(text(), 'Password must be filled.')]")
        );

        Assert.assertEquals(errorMsg.getText().trim(), "Password must be filled.");

        Reporter.log("✅ TC03 BERHASIL: Validasi password kosong muncul dengan benar", true);
    }

    @Test
    public void testLoginWrongCredentials() {
        Reporter.log("TC04 - Login gagal karena email atau password salah", true);

        driver.findElement(By.id("email")).clear();
        driver.findElement(By.id("password")).clear();

        driver.findElement(By.id("email")).sendKeys("salah@example.com");
        driver.findElement(By.id("password")).sendKeys("passwordSalah");
        driver.findElement(By.xpath("//button[contains(., 'Sign In')]")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement errorMsg = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[contains(@class,'bg-red-500')]//span[normalize-space()='Your account is incorrect or does not exist']")
                )
        );

        Assert.assertEquals(
                errorMsg.getText().trim(),
                "Your account is incorrect or does not exist"
        );

        Reporter.log("✅ TC04 BERHASIL: Validasi kredensial salah muncul dengan benar", true);
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            Reporter.log("Browser ditutup, semua test selesai", true);
        }
    }
}
