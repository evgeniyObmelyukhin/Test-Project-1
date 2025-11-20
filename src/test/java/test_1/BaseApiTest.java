package test_1;

import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;

import static io.restassured.RestAssured.given;

public abstract class BaseApiTest {

    protected static final String BASE_URI = "https://develop-synergysoft-lms-env2.c14.syndev.ru";
    private static final String TOKEN_ENDPOINT = "https://authdev2.synergy.ru/auth/realms/clients/protocol/openid-connect/token";

    private static String token;

    @BeforeAll
    static void setup() {
        RestAssured.baseURI = BASE_URI;
    }


    protected String getAccessToken() {
        if (token == null) {

            System.out.println("=== Получение токена ===");

            token = given()
                    .contentType("application/x-www-form-urlencoded")
                    .formParam("grant_type", "password")
                    .formParam("client_id", "public")
                    .formParam("scope", "openid email")
                    .formParam("username", "test-teacher4-lms@synergy.ru")
                    .formParam("password", "Tera5575")
                    .post(TOKEN_ENDPOINT)
                    .then()
                    .log().all()
                    .statusCode(200)
                    .extract()
                    .path("access_token");

            System.out.println("Токен получен: " + (token != null ? "успешно" : "НЕ УДАЛОСЬ"));
            if (token != null) {
                System.out.println("Длина токена: " + token.length());
            }
        }

        return token;
    }
}



