package test_2;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.BeforeAll;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import static io.restassured.RestAssured.given;

public class BaseApiTest2 {

    protected static final String BASE_URI = "https://develop-synergysoft-lms-env2.c14.syndev.ru";
    private static final String TOKEN_ENDPOINT = "https://authdev2.synergy.ru/auth/realms/clients/protocol/openid-connect/token";
    private static String cachedToken;

    @BeforeAll
    static void configureRestAssured() {
        RequestSpecification specification = new RequestSpecBuilder()
                .setBaseUri(BASE_URI)
                .setContentType(ContentType.JSON)
                .addHeader("accept", "application/json, text/plain, */*")
                .addHeader("cache-control", "no-cache")
                .addHeader("pragma", "no-cache")
                .addHeader("origin", "https://develop-synergysoft-lms-singlespa.c14.syndev.ru")
                .addHeader("referer", "https://develop-synergysoft-lms-singlespa.c14.syndev.ru/materials/categories")
                .log(LogDetail.ALL)
                .build();

        RestAssured.requestSpecification = specification;
        RestAssured.filters(new RequestLoggingFilter(), new ResponseLoggingFilter());
    }

    protected String getAccess2Token() {
        if (cachedToken == null) {
            cachedToken = requestFreshToken();
        }
        return cachedToken;
    }

    protected String requestFreshToken() {
        String login = System.getProperty("api.login",
                System.getenv().getOrDefault("API_LOGIN", "test-teacher4-lms@synergy.ru"));
        String password = System.getProperty("api.password",
                System.getenv().getOrDefault("API_PASSWORD", "Tera5575")); // Исправлено здесь

        System.out.println("Используется логин: " + login);
        System.out.println("Используется пароль: " + (password != null ? "***" : "null"));

        Map<String, String> formParams = new HashMap<>();
        formParams.put("grant_type", "password");
        formParams.put("client_id", "public");
        formParams.put("scope", "openid email");
        formParams.put("username", login);
        formParams.put("password", password);

        return Objects.requireNonNull(
                given()
                        .contentType(ContentType.URLENC)
                        .formParams(formParams)
                        .post(TOKEN_ENDPOINT)
                        .then()
                        .log().all()
                        .statusCode(200)
                        .extract()
                        .path("access_token"),
                "Поле access_token не найдено в ответе авторизации");
    }
}