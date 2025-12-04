package br.com.agi.dogapi.tests;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class DogApiTests {

    @BeforeAll
    static void setup() {
        RestAssured.baseURI = "https://dog.ceo/api";
    }

    @Test
    @DisplayName("GET /breeds/list/all deve retornar lista de raças com status success")
    void shouldListAllBreeds() {
        given()
        .when()
            .get("/breeds/list/all")
        .then()
            .statusCode(200)
            .contentType(ContentType.JSON)
            .body("status", equalTo("success"))
            .body("message.size()", greaterThan(0));
    }

    @Test
    @DisplayName("GET /breed/{breed}/images deve retornar imagens para uma raça válida")
    void shouldReturnImagesForValidBreed() {
        String breed = "hound";

        given()
            .pathParam("breed", breed)
        .when()
            .get("/breed/{breed}/images")
        .then()
            .statusCode(200)
            .contentType(ContentType.JSON)
            .body("status", equalTo("success"))
            .body("message.size()", greaterThan(0))
            .body("message[0]", startsWith("https://"));
    }

    @Test
    @DisplayName("GET /breed/{breed}/images deve retornar erro para raça inexistente")
    void shouldReturnErrorForInvalidBreed() {
        String nonExistingBreed = "breed-that-definitely-does-not-exist";

        given()
            .pathParam("breed", nonExistingBreed)
        .when()
            .get("/breed/{breed}/images")
        .then()
            .statusCode(404)
            .contentType(ContentType.JSON)
            .body("status", anyOf(equalTo("error"), equalTo("fail")))
            .body("message", notNullValue());
    }

    @Test
    @DisplayName("GET /breeds/image/random deve retornar uma URL de imagem válida")
    void shouldReturnRandomImage() {
        given()
        .when()
            .get("/breeds/image/random")
        .then()
            .statusCode(200)
            .contentType(ContentType.JSON)
            .body("status", equalTo("success"))
            .body("message", allOf(
                    notNullValue(),
                    startsWith("http")));
    }
}
