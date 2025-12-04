package br.com.agi.blog.tests;

import br.com.agi.blog.pages.BlogHomePage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class SearchTests {

    private WebDriver driver;
    private BlogHomePage blogHomePage;

    @BeforeEach
    void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        blogHomePage = new BlogHomePage(driver);
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("Deve retornar artigos para um termo de busca existente")
    void shouldReturnArticlesForExistingTerm() {
        blogHomePage.open();
        blogHomePage.searchFor("empréstimo");

        List<WebElement> results = blogHomePage.getSearchResults();
        assertFalse(results.isEmpty(), "Era esperado ao menos um artigo na lista de resultados.");
    }

    @Test
    @DisplayName("Deve manter o termo de busca preenchido no campo de pesquisa após submeter")
    void shouldKeepSearchTermInSearchField() {
        String term = "cartão de crédito";

        blogHomePage.open();
        blogHomePage.searchFor(term);

        String currentSearchTerm = blogHomePage.getCurrentSearchTerm();
        assertEquals(term, currentSearchTerm,
                "O campo de pesquisa deveria manter o termo utilizado na busca.");
    }
}
