package tests.restapi;

import base.BaseTest;
import body.CreateUserBody;
import io.restassured.response.Response;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.Utils;

import java.io.FileWriter;
import java.io.IOException;

import static io.restassured.RestAssured.given;


public class CreateUserTest extends BaseTest {

    @Test(description = "Create")
    public void createUser() throws IOException {
        // 🔹 Buat body dari class CreateUserBody
        CreateUserBody bodyObj = new CreateUserBody();
        JSONObject requestBody = bodyObj.getBodyCreateUser(
                Utils.generateRandomUsername(),
                Utils.generateRandomEmail(),
                Utils.generateRandomPassword()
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

        System.out.println("🧾 Response: " + response.asPrettyString());

        // 🔹 Validasi status code
        Assert.assertEquals(response.getStatusCode(), 200, "Expected status code 200 for successful registration");
        System.out.println("✅ Status Code = " + response.getStatusCode() + " | User Successfully Registered.");

        // 🔹 Ambil ID & token dari response
        String userId = response.jsonPath().getString("id");
        String token = response.jsonPath().getString("token");

        System.out.println("🆔 User ID: " + userId);
        System.out.println("🔑 Token: " + token);

        // 🔹 Simpan ID & token ke file JSON
        JSONObject userJson = new JSONObject();
        userJson.put("user_id", userId);
        userJson.put("token", token);

        try (FileWriter file = new FileWriter("src/main/resources/json/user_data.json")) {
            file.write(userJson.toString(4)); // 4 = indentation
            file.flush();
        }

        System.out.println("💾 User data successfully saved to user_data.json");
    }
}