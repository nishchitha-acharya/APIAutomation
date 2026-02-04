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

public class EditMilestone extends BaseTests {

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

 @Test(priority = 9)
    public void tc_edit_Milestone() {

        Map<String, Object> body = milestoneBody("milestone! edited", null);

       Response response = given().spec(requestSpec)
                .body(body)
        .when()
               .patch("https://durjaya.engagedly.com/growth/v1/development-plans/"+idpId +"/milestones/"+milestoneID)
                        .then()
                .statusCode(200)
               .body("description", equalTo("milestone! edited")).extract().response();
        ExtentListeners.logToReport("Status Code: " + response.getStatusCode());
        ExtentListeners.logToReport("Response Body: " + response.getBody().asPrettyString());
    } 


    @Test(priority = 10)
    public void tc_edit_MilestoneWith_SpecialCharacter() {

        String specialText = "@#$%^&*()_+_";

        Map<String, Object> body = milestoneBody(specialText, null);

       Response response= given().spec(requestSpec)
                .body(body)
        .when()
         
        .patch("https://durjaya.engagedly.com/growth/v1/development-plans/"+idpId +"/milestones/"+milestoneID)

        .then()
                .statusCode(200)
                .body("description", equalTo(specialText)).extract().response();  
        ExtentListeners.logToReport("Status Code: " + response.getStatusCode());
        ExtentListeners.logToReport("Response Body: " + response.getBody().asPrettyString());
    }
 

    @Test(priority = 11)
    public void tc_edit_MilestoneWith_DueDate() {

        String date = currentFormattedDate();
        

       Map<String, Object> body = milestoneBody("milestone with date", date);

       Response response =given().spec(requestSpec)
                .body(body)
        .when()
        .patch("https://durjaya.engagedly.com/growth/v1/development-plans/"+idpId +"/milestones/"+milestoneID)
        .then()
                .statusCode(200)
                .body("description", equalTo("milestone with date")).extract().response();
        ExtentListeners.logToReport("Status Code: " + response.getStatusCode());
        ExtentListeners.logToReport("Response Body: " + response.getBody().asPrettyString());
             
    }  
  
}
