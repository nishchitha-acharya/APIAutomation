package Learning.Tests;
import TestComponent.BaseTests;
import static io.restassured.RestAssured.given;
import static io.restassured.matcher.RestAssuredMatchers.*;

import static org.hamcrest.Matchers.*;

import java.util.HashMap;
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

public class FetchCourse extends BaseTests {

    @Test(priority = 5)
    public void fetchCourse() {

        System.out.println(CourseID);
      

        Response response = requestSpec
                
                .when()
                .get("https://durjaya.engagedly.com/learning/v1/courses/"+CourseID)
                .then()
                .statusCode(200)
                .extract()
                .response();

        ExtentListeners.logToReport("Status Code: " + response.getStatusCode());
        ExtentListeners.logToReport("Response Body: " + response.getBody().asPrettyString());
    }
}