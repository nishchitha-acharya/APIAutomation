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
import TestComponent.ExtentListeners;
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
  
  @Test(priority = 5)
    public void createMilestone() {

        Map<String, Object> body = milestoneBody("milestone!", null);

        Response response =  given().spec(requestSpec)
                .body(body)
        .when()
                .post("https://durjaya.engagedly.com/growth/v1/development-plans/" + idpId + "/milestones")
        .then()
                .statusCode(201)
                .body("description", equalTo("milestone!"))
                .extract().response();
        milestoneID = response.path("id").toString();
        System.out.println("Created IDP ID: " + milestoneID);
        ExtentListeners.logToReport("Status Code: " + response.getStatusCode());
        ExtentListeners.logToReport("Response Body: " + response.getBody().asPrettyString());
    }
  


    @Test(priority = 6)
    public void createMilestoneWithSpecialCharacter() {

        String specialText = "@#$%^&*()_+_";

        Map<String, Object> body = milestoneBody(specialText, null);

      Response response=  given().spec(requestSpec)
                .body(body)
        .when()
                .post("https://durjaya.engagedly.com/growth/v1/development-plans/" + idpId + "/milestones")
        .then()
                .statusCode(201)
                .body("description", equalTo(specialText)).extract().response();
        ExtentListeners.logToReport("Status Code: " + response.getStatusCode());
        ExtentListeners.logToReport("Response Body: " + response.getBody().asPrettyString());
    } 
 

    @Test(priority = 7)
    public void tc_createMilestone_WithDueDate() {

        String date = currentFormattedDate();
        

        Map<String, Object> body = milestoneBody("new milestone with date", date);

      Response response=  given().spec(requestSpec)
                .body(body)
        .when()
                .post("https://durjaya.engagedly.com/growth/v1/development-plans/"+ idpId +"/milestones")
        .then()
                .statusCode(201)
                .body("description", equalTo("new milestone with date")).extract().response();
        ExtentListeners.logToReport("Status Code: " + response.getStatusCode());
        ExtentListeners.logToReport("Response Body: " + response.getBody().asPrettyString());
             
    }
    //Since due date is not mandatory milestone will be created with invalid date format but date will not be added 
    @Test(priority = 8)
    public void tc_createMilestone_InvalidDateFormat() {
        Map<String, Object> body = milestoneBody("Invalid date", "15/31/2025");

       Response response= given().spec(requestSpec)
        .body(body)
        .when()
                .post("https://durjaya.engagedly.com/growth/v1/development-plans/"+ idpId +"/milestones")
        .then()
                .statusCode(201).extract().response();
        ExtentListeners.logToReport("Status Code: " + response.getStatusCode());
        ExtentListeners.logToReport("Response Body: " + response.getBody().asPrettyString());
    } 
}