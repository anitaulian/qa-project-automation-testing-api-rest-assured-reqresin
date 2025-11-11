package tests.restapi;

import base.BaseTest;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import utils.ConfigReader;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class GetAllUsersTest extends BaseTest {

    @Test(description = "GET - Retrieve all users across all pages from Reqres API and print JSON response")
    public void getAllUsersAllPages() {
        System.out.println("\n🚀 Starting test: Get All Users (All Pages + Show Response)");

        int currentPage = 1;
        int totalPages;
        int totalUsers = 0;

        do {
            // 🔹 Kirim request GET untuk page tertentu
            Response response = given()
                    .header("Accept", "application/json")
                    .header("x-api-key", apiKey)
                    .when()
                    .get("/api/users?page=" + currentPage)
                    .then()
                    .extract().response();

            // 🔹 Validasi status code
            Assert.assertEquals(response.getStatusCode(), 200, "Expected 200 for successful get all user");
            System.out.println("✅ Status Code = " + response.getStatusCode() + " | Get All User Successfully.");

            // 🔹 Cetak full response JSON agar muncul seperti di dokumentasi
            System.out.println("\n🧾 Response (Page " + currentPage + "):\n" + response.asPrettyString());

            // 🔹 Ambil info pagination
            totalPages = response.jsonPath().getInt("total_pages");
            int page = response.jsonPath().getInt("page");
            int perPage = response.jsonPath().getInt("per_page");
            int usersOnPage = response.jsonPath().getList("data").size();
            totalUsers += usersOnPage;

            // 🔹 Log ringkas untuk QA report
            System.out.printf("📄 Page %d/%d | per_page: %d | users: %d%n", page, totalPages, perPage, usersOnPage);

            // 🔹 Contoh ambil satu user dari page ini
            String firstName = response.jsonPath().getString("data[1].first_name");
            String email = response.jsonPath().getString("data[3].email");
            System.out.printf("👤 Example user on this page is : %s (%s)%n", firstName, email);
            System.out.println("\n===============================================");

            currentPage++;

        } while (currentPage <= totalPages);

        // 🔹 Validasi total user
        Assert.assertTrue(totalUsers > 0, "Total user tidak boleh 0");
        System.out.println("\n✅ Total users across all pages: " + totalUsers);
        System.out.println("🎉 Successfully fetched and validated all pages!");
    }
}