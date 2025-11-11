package tests.restapi;

import base.BaseTest;
import body.UpdateUserBodyAsIs;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class UpdateUserAsIsTest extends BaseTest {

    @Test(description = "PUT - Update user by ID with defined name and job")
    public void updateUserAsIs() {
        System.out.println("\n🚀 Starting test: Update User by ID (with name & job)");

        // 🔹 ID user yang mau di-update
        int userId = 2;

        // 🔹 Buat body dari class UpdateUserBodyAsIs
        UpdateUserBodyAsIs bodyObj = new UpdateUserBodyAsIs();
        JSONObject requestBody = bodyObj.getBodyUpdateUserAsIs("morpheus", "zion resident");

        // 🔹 Kirim PUT request dengan body
        Response response = given()
                .header("x-api-key", apiKey)
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .body(requestBody.toString())
                .when()
                .put("/api/users/" + userId)
                .then()
                .extract().response();

        // 🔹 Tampilkan request & response di console
        System.out.println("📤 Request Body: " + requestBody.toString(4));
        System.out.println("📥 Response: " + response.asPrettyString());

        // 🔹 Validasi status code
        Assert.assertEquals(response.getStatusCode(), 200, "Expected 200 for successful update");
        System.out.println("✅ Status Code = " + response.getStatusCode() + " | User successfully updated.");

        // 🔹 Validasi field response
        String name = response.jsonPath().getString("name");
        String job = response.jsonPath().getString("job");
        String updatedAt = response.jsonPath().getString("updatedAt");

        Assert.assertEquals(name, "morpheus", "Name should match the request body");
        Assert.assertEquals(job, "zion resident", "Job should match the request body");
        Assert.assertNotNull(updatedAt, "updatedAt should not be null");

        System.out.printf("👤 name: %s | job: %s | 🕒 updatedAt: %s%n", name, job, updatedAt);
        System.out.println("===============================================");
    }
}
