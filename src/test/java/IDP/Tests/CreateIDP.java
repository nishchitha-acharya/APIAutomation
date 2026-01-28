package IDP.Tests;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import org.testng.annotations.Test;

import TestComponent.BaseTests;
import TestComponent.ExtentListeners;
import io.restassured.response.Response;

public class CreateIDP extends BaseTests {

    // Returns today's date in "Dec 01, 2025" format
    public String currentFormattedDate() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy", Locale.ENGLISH);
        return LocalDate.now().format(formatter);
    }

    // ------------------- 1️⃣ CREATE IDP (POSITIVE) -------------------
    @Test(priority = 1)
    public void createIdp() {

        idpTitle = "Learn automation " + System.currentTimeMillis();

        String uiDate = currentFormattedDate(); // "Dec 01, 2025"

        Map<String, Object> body = new HashMap<>();
        body.put("title", idpTitle);
        body.put("start_date", uiDate);
        body.put("end_date", uiDate);
        body.put("description", "IDP created via automation");

        Response response =
                given().spec(requestSpec)
                        .body(body)
                .when()
                        .post("https://durjaya.engagedly.com/growth/v1/development-plans")
                .then()
                        .statusCode(201)
                        .body("title", equalTo(idpTitle))
                        .body("start_date", equalTo(uiDate))
                        .body("end_date", equalTo(uiDate))
                        .extract().response();

        idpId = response.path("id").toString();
        System.out.println("Created IDP ID: " + idpId);

        ExtentListeners.logToReport("Status Code: " + response.getStatusCode());
       ExtentListeners.logToReport("Response Body: " + response.getBody().asPrettyString());
    } 

    // ------------------- 2️⃣ MANDATORY FIELD NEGATIVE TEST -------------------
    @Test(priority = 2)
    public void mandatoryValidation() {

        Map<String, Object> body = new HashMap<>();
        body.put("title", "");
        body.put("start_date", "");
        body.put("end_date", "");

        Response response =
                given().spec(requestSpec)
                        .body(body)
                .when()
                        .post("https://durjaya.engagedly.com/growth/v1/development-plans")
                .then()
                        .statusCode(422)
                        .body("error_code", equalTo("ValidationError"))
                        .body("errors[0].messages.errors[0].message", equalTo("can't be blank"))
                        .extract().response();

        ExtentListeners.logToReport("Status Code: " + response.getStatusCode());
        ExtentListeners.logToReport("Response Body: " + response.getBody().asPrettyString());
    }

    // ------------------- 3️⃣ SPECIAL CHARACTER TITLE -------------------
    @Test(priority = 3)
    public void withSpecialCharacters() {

        String title = "!@#$%^&*P_PLKkkf!@#$%*(OW:?<M??nw>;";
        String uiDate = "Jul 30, 2025"; // send in "MMM dd, yyyy" format

        Map<String, Object> body = new HashMap<>();
        body.put("title", title);
        body.put("start_date", uiDate);
        body.put("end_date", uiDate);

        Response response =
                given().spec(requestSpec)
                        .body(body)
                .when()
                        .post("https://durjaya.engagedly.com/growth/v1/development-plans")
                .then()
                        .statusCode(201)
                        .body("title", equalTo(title))
                        .body("start_date", equalTo(uiDate))
                        .body("end_date", equalTo(uiDate))
                        .extract().response();

        idpId1 = response.path("id").toString();

        ExtentListeners.logToReport("Status Code: " + response.getStatusCode());
       ExtentListeners.logToReport("Response Body: " + response.getBody().asPrettyString());
    } 
}

	

	
