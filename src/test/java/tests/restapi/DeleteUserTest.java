package tests.restapi;

import base.BaseTest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class DeleteUserTest extends BaseTest {

    @Test(description = "DELETE - Delete user by ID")
    public void deleteUser() {
        System.out.println("\n🚀 Starting test: Delete User by ID");

        // 🔹 ID user yang akan dihapus
        int userId = 2;

        // 🔹 Kirim DELETE request
        Response response = given()
                .header("x-api-key", apiKey)
                .header("Accept", "application/json")
                .when()
                .delete("/api/users/" + userId)
                .then()
                .extract().response();

        // 🔹 Tampilkan status line & body di console
        System.out.println("📥 Response Status Line: " + response.getStatusLine());
        System.out.println("📥 Response Body: " + response.asString()); // biasanya kosong untuk 204

        // 🔹 Validasi status code
        Assert.assertEquals(response.getStatusCode(), 200, "Expected status code 200 for successful registration");
        System.out.println("✅ Status Code = " + response.getStatusCode() + " | User Successfully Registered.");

        System.out.println("===============================================");
    }
}
