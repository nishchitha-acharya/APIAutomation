package IDP.Tests;
import static io.restassured.RestAssured.given;
import static io.restassured.matcher.RestAssuredMatchers.*;

import static org.hamcrest.Matchers.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import TestComponent.BaseTests;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class CreateMilestone extends BaseTests {

    // Helper to format date: Oct 10, 2025
    public String currentFormattedDate() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy", Locale.ENGLISH);
        return LocalDate.now().format(formatter);
    }

    // Helper – Builds body map
    public Map<String, Object> milestoneBody(String desc, String date) {
        Map<String, Object> body = new HashMap<>();
        body.put("description", desc);
        if (date != null) {
            body.put("end_date", date);
        }
        return body;
    }


    // ---------------------------
    //       TEST CASES
    // ---------------------------

   @Test(priority = 4)
    public void createMilestone() {

        Map<String, Object> body = milestoneBody("milestone!", null);

        given().spec(requestSpec)
                .body(body)
        .when()
                .post("https://durjaya.engagedly.com/growth/v1/development-plans/" + idpId + "/milestones")
        .then()
                .statusCode(201)
                .body("description", equalTo("milestone!"));
    }


    @Test(priority = 5)
    public void createMilestoneWithSpecialCharacter() {

        String specialText = "@#$%^&*()_+_";

        Map<String, Object> body = milestoneBody(specialText, null);

        given().spec(requestSpec)
                .body(body)
        .when()
                .post("https://durjaya.engagedly.com/growth/v1/development-plans/" + idpId + "/milestones")
        .then()
                .statusCode(201)
                .body("description", equalTo(specialText));  
    }
 

    @Test(priority = 6)
    public void createMilestoneWithDueDate() {

        String date = currentFormattedDate();
        

        Map<String, Object> body = milestoneBody("new milestone with date", date);

        given().spec(requestSpec)
                .body(body)
        .when()
                .post("https://durjaya.engagedly.com/growth/v1/development-plans/9145/milestones")
        .then()
                .statusCode(201)
                .body("description", equalTo("new milestone with date"));
             
    }
    @Test(priority = 7)
    public void tc_createMilestone_InvalidDateFormat() {
        Map<String, Object> body = milestoneBody("Invalid date", "2025/10/05");

        given().spec(requestSpec)
        .body(body)
        .when()
                .post("https://durjaya.engagedly.com/growth/v1/development-plans/9145/milestones")
        .then()
                .statusCode(422);
    }
}