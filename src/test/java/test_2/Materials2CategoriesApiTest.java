package test_2;

import io.restassured.http.ContentType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static io.restassured.RestAssured.given;

class Materials2CategoriesApiTest extends BaseApiTest2 {

    @Test
    @DisplayName("POST /materials/categories/list -> 200 OK")
    void materialsCategoriesListReturns200() {
        Map<String, Object> requestPayload = Map.of(
                "page", 1,
                "per_page", 25,
                "filter", Map.of(
                        "parent_id_null", true,
                        "author_id_eq", "38574e56-6e2a-4c74-b80f-dd140f37b8d0"
                )
        );

        String token = getAccess2Token();
        System.out.println("Токен получен: " + (token != null ? "успешно, длина: " + token.length() : "НЕ УДАЛОСЬ"));

        given()
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + token) // Исправлено: с большой буквы
                .header("sec-ch-ua", "\"Chromium\";v=\"142\", \"Google Chrome\";v=\"142\", \"Not_A Brand\";v=\"99\"")
                .header("sec-ch-ua-mobile", "?0")
                .header("sec-ch-ua-platform", "\"Windows\"")
                .header("sec-fetch-dest", "empty")
                .header("sec-fetch-mode", "cors")
                .header("sec-fetch-site", "same-site")
                .header("user-agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/142.0.0.0 Safari/537.36")
                .body(requestPayload)
                .when()
                .post("/materials/categories/list")
                .then()
                .log().all()
                .statusCode(200);
    }
}