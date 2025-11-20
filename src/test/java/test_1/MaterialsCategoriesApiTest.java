package test_1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;

public class MaterialsCategoriesApiTest extends BaseApiTest {

    @BeforeEach
    void printTestStart() {
        System.out.println("=== Начало теста ===");
    }

    @Test
    @DisplayName("POST /materials/categories/list -> 200 OK")
    void materialsCategoriesListReturns200() {
        System.out.println("=== Вызов метода materialsCategoriesListReturns200 ===");

        String requestBody = """
                {
                  "page": 1,
                  "per_page": 25,
                  "filter": {
                    "parent_id_null": true,
                    "author_id_eq": "38574e56-6e2a-4c74-b80f-dd140f37b8d0"
                  }
                }
                """;

        System.out.println("Отправляемый JSON: " + requestBody);
        System.out.println("Токен: " + getAccessToken());

        given()
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + getAccessToken())
                .header("accept", "application/json, text/plain, */*")
                .body(requestBody)
                .when()
                .post("/materials/categories/list")
                .then()
                .log().all()
                .statusCode(200);

    }
}



