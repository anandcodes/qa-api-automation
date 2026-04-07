package tests;

import io.restassured.RestAssured;
import org.junit.jupiter.api.*;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class SampleApiTest {

    @BeforeAll
    static void setup() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }

    @Test
    @Order(1)
    @DisplayName("GET /posts/1 - should return correct post")
    void testGetPostById() {
        given()
                .when()
                .get("/posts/1")
                .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("userId", notNullValue())
                .body("title", not(emptyString()));
    }

    @Test
    @Order(2)
    @DisplayName("GET /posts - should return list of posts")
    void testGetAllPosts() {
        given()
                .when()
                .get("/posts")
                .then()
                .statusCode(200)
                .body("size()", greaterThan(0));
    }

    @Test
    @Order(3)
    @DisplayName("GET invalid post - should return 404")
    void testInvalidPost() {
        given()
                .when()
                .get("/posts/9999")
                .then()
                .statusCode(404);
    }

    @Test
    @Order(4)
    @DisplayName("INTENTIONAL FAILURE - to test CI behavior")
    void testFailureScenario() {
        given()
                .when()
                .get("/posts/1")
                .then()
                .statusCode(200)
                .body("id", equalTo(999)); // ❌ This will fail intentionally
    }
}