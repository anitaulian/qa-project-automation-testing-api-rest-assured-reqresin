package tests.restapi;

import base.BaseTest;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utils.ConfigReader;

import static io.restassured.RestAssured.given;

import static org.hamcrest.Matchers.*;

public class GetUserByIdTest extends BaseTest {
    // 🔹 Data-driven untuk beberapa ID user
    @DataProvider(name = "userIds")
    public Object[][] userIds() {
        return new Object[][]{
                {1}, {2}, {3} // kamu bisa tambah sesuai kebutuhan
        };
    }

    @Test(dataProvider = "userIds", description = "GET - Retrieve user by specific ID from Reqres API and validate response")
    public void getUserById(int userId) {
        System.out.println("\n🚀 Starting test: Get User by ID (" + userId + ")");

        // 🔹 Kirim request GET dengan header dan path param
        Response response = given()
                .header("Accept", "application/json")
                .header("x-api-key", apiKey)
                .pathParam("id", userId)
                .when()
                .get("/api/users/{id}")
                .then()
                .body("data.id", equalTo(userId)) // ✅ Validasi ID sama
                .body("data.email", containsString("@reqres.in")) // ✅ Format email benar
                .body("data.first_name", not(emptyString())) // ✅ Ada nama depan
                .body("data.last_name", not(emptyString()))  // ✅ Ada nama belakang
                .body("data.avatar", containsString("https")) // ✅ Avatar berupa URL
                .extract().response();

        // 🔹 Validasi status code
        Assert.assertEquals(response.getStatusCode(), 200, "Expected 200 for successful get user by id");
        System.out.println("✅ Status Code = " + response.getStatusCode() + " | Get User By ID Successfully.");

        // 🔹 Cetak response JSON biar muncul di log (seperti di dokumentasi)
        System.out.println("\n🧾 Response Body (User ID: " + userId + "):\n" + response.asPrettyString());

        // 🔹 Ambil data user untuk laporan QA
        String email = response.jsonPath().getString("data.email");
        String firstName = response.jsonPath().getString("data.first_name");
        String lastName = response.jsonPath().getString("data.last_name");

        System.out.printf("👤 Example user data → %s %s (%s)%n", firstName, lastName, email);
        System.out.println("===============================================");

        // 🔹 Assertion tambahan
        Assert.assertTrue(email.endsWith("@reqres.in"), "Email format tidak sesuai");
    }
}
