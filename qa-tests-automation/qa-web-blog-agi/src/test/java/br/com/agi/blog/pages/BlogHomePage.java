package br.com.agi.blog.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BlogHomePage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Seleciona campos de busca típicos de WordPress:
    // - input[type='search']
    // - input[name='s']
    private final By searchInputsLocator = By.cssSelector("input[type='search'], input[name='s']");
    private final By articleLocator = By.cssSelector("article");

    private static final String BASE_URL = "https://blogdoagi.com.br/";

    public BlogHomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get(BASE_URL);
    }

    public void searchFor(String term) {
        WebElement input = wait.until(d -> {
            List<WebElement> candidates = d.findElements(searchInputsLocator);
            for (WebElement candidate : candidates) {
                if (candidate.isDisplayed() && candidate.isEnabled()) {
                    return candidate;
                }
            }
            throw new RuntimeException("Search input not found or not visible.");
        });

        input.clear();
        input.sendKeys(term);
        input.sendKeys(Keys.ENTER);
    }

    public List<WebElement> getSearchResults() {
        return wait.until(d -> {
            List<WebElement> articles = d.findElements(articleLocator);
            if (articles == null || articles.isEmpty()) {
                throw new RuntimeException("No articles found in search results yet.");
            }
            return articles;
        });
    }

    public String getCurrentSearchTerm() {
        WebElement input = driver.findElement(searchInputsLocator);
        return input.getAttribute("value");
    }
}
