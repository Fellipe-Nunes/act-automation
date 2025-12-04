# QA Web - Blog do Agi

Automação Web (Selenium + JUnit) para validar a busca de artigos no Blog do Agi.

## Stack

- Java 11+ (recomendado Java 17)
- Gradle
- JUnit Jupiter
- Selenium WebDriver
- WebDriverManager
- Navegador: Google Chrome

## Como rodar

Na raiz do projeto:

```bash
gradle test
```

Os testes vão:
- Abrir `https://blogdoagi.com.br/`
- Realizar buscas por termos específicos
- Validar que há resultados e que o termo permanece no campo de busca

## Estrutura

- `src/test/java/br/com/agi/blog/pages/BlogHomePage.java`  
  Page Object da home do blog.

- `src/test/java/br/com/agi/blog/tests/SearchTests.java`  
  Testes de busca (cenários de pesquisa de artigos).
