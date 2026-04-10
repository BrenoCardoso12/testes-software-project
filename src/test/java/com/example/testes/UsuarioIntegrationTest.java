package com.example.testes;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
public class UsuarioIntegrationTest {

    private WebDriver driver;

    @BeforeEach
    void setup(){
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
    }

    @Test
    void deveInserirUsuario(){
        driver.get("http://localhost:8080");

        driver.findElement(By.id("nome")).sendKeys("Breno88");
        driver.findElement(By.id("email")).sendKeys("testr@email.com");

        driver.findElement(By.tagName("button")).click();
    }

    @AfterEach
    void tearDown(){
        driver.quit();
    }
}
