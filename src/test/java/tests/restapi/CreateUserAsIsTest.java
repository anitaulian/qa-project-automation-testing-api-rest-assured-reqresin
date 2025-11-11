package tests.restapi;

import base.BaseTest;
import body.CreateUserAsIsBody;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.FileWriter;
import java.io.IOException;

import static io.restassured.RestAssured.given;

public class CreateUserAsIsTest extends BaseTest {

    @Test(description = "POST - Register user with defined email and password")
    public void createUserAsIs() throws IOException {
        System.out.println("\n🚀 Starting test: Create User (As-Is, defined email & password)");

        // 🔹 Buat body dari class CreateUserAsIsBody
        CreateUserAsIsBody bodyObj = new CreateUserAsIsBody();
        JSONObject requestBody = bodyObj.getBodyCreateUserAsIsBody(
                "eve.holt@reqres.in",
                "pistol"
        );

        // 🔹 Kirim POST request ke /register
        Response response = given()
                .header("x-api-key", apiKey)
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .body(requestBody.toString())
                .when()
                .post("/api/register")
                .then()
                .extract().response();

        // 🔹 Tampilkan request & response
        System.out.println("📤 Request Body: " + requestBody.toString(4));
        System.out.println("📥 Response: " + response.asPrettyString());

        // 🔹 Validasi status code
        Assert.assertEquals(response.getStatusCode(), 200, "Expected status code 200 for successful registration");
        System.out.println("✅ Status Code = " + response.getStatusCode() + " | User successfully registered.");

        // 🔹 Ambil ID & token dari response
        int userId = response.jsonPath().getInt("id");
        String token = response.jsonPath().getString("token");

        Assert.assertNotNull(userId, "User ID should not be null");
        Assert.assertNotNull(token, "Token should not be null");

        System.out.printf("🆔 User ID: %d%n🔑 Token: %s%n", userId, token);
        System.out.println("===============================================");

        // 🔹 Simpan ID & token ke file JSON
        JSONObject userJson = new JSONObject();
        userJson.put("id", userId);
        userJson.put("token", token);

        try (FileWriter file = new FileWriter("src/main/resources/json/user_data_asis.json")) {
            file.write(userJson.toString(4)); // indentasi biar rapi
            file.flush();
        }

        System.out.println("💾 User data successfully saved to user_data_asis.json");
    }
}
