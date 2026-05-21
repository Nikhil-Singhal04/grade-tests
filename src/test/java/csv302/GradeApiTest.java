package csv302;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

public class GradeApiTest {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }

    @Test
    public void testGetAllPosts() {

        Response response =
                given()
                        .when()
                        .get("/posts")
                        .then()
                        .statusCode(200)
                        .extract()
                        .response();

        Assert.assertTrue(response.jsonPath().getList("").size() > 0);
    }

    @Test
    public void testGetSinglePost() {

        Response response =
                given()
                        .when()
                        .get("/posts/1")
                        .then()
                        .statusCode(200)
                        .extract()
                        .response();

        Assert.assertEquals(response.jsonPath().getInt("id"), 1);

        String title = response.jsonPath().getString("title");

        Assert.assertNotNull(title);
        Assert.assertFalse(title.isEmpty());
    }

    @Test
    public void testCreatePost() {

        String requestBody = "{\n" +
                "\"title\":\"API Testing\",\n" +
                "\"body\":\"Learning REST Assured\",\n" +
                "\"userId\":1\n" +
                "}";

        Response response =
                given()
                        .header("Content-Type", "application/json")
                        .body(requestBody)
                        .when()
                        .post("/posts")
                        .then()
                        .statusCode(201)
                        .extract()
                        .response();

        Assert.assertEquals(
                response.jsonPath().getString("title"),
                "API Testing"
        );
    }

    @Test
    public void testInvalidPost() {

        given()
                .when()
                .get("/posts/99999")
                .then()
                .statusCode(404);
    }

    @Test
    public void testDeletePost() {

        given()
                .when()
                .delete("/posts/1")
                .then()
                .statusCode(200);
    }
}