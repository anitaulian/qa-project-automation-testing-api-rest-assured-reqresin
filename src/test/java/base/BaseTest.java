package base;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;
import utils.ConfigReader;

public class BaseTest {

    protected String apiKey; // 🔑 Biar bisa diakses di semua subclass test

    @BeforeClass
    public void setup() {
        try {
            // 🔹 Set Base URI dari config.properties
            RestAssured.baseURI = ConfigReader.getProperty("baseUrl");

            // 🔹 Set API Key global
            apiKey = "reqres-free-v1";

            // 🔹 Log info QA
            System.out.println("🌐 Base URI set to: " + RestAssured.baseURI);
            System.out.println("🔑 Using API Key: " + apiKey);

        } catch (Exception e) {
            throw new RuntimeException("❌ Failed to initialize BaseTest: " + e.getMessage());
        }
    }
}
