package restassured;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

public class GetApiTest {



    @Test
    public void getUsers() {

        baseURI = "https://reqres.in";

        given()
                .relaxedHTTPSValidation()   // 🔥 THIS LINE FIXES
                .when()
                .get("/api/users?page=2")
                .then()
                .statusCode(200);
    }

}
