package tests;

import base.BaseTest;
import payloads.CreateUserPayload;
import payloads.CreateUserResponse;
import utils.RequestSpecBuilderUtil;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

import static org.testng.Assert.*;

public class CreateUserTest extends BaseTest {

    @Test
    public void createUserAndValidateResponse() {

        CreateUserPayload payload = new CreateUserPayload();
        payload.setName("Saloni");
        payload.setJob("QA Engineer");

        CreateUserResponse response = 
                given()
                    .spec(RequestSpecBuilderUtil.getRequestSpec())
                    .body(payload)
                .when()
                    .post("/users")
                .then()
                    .statusCode(201)
                    .extract()
                    .as(CreateUserResponse.class);

        // Java validations
        assertEquals(response.getName(), "Saloni");
        assertEquals(response.getJob(), "QA Engineer");
        assertNotNull(response.getId());
    }
}
