package Learning.Tests;
import java.util.HashMap;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import TestComponent.BaseTests;
import TestComponent.ExtentListeners;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

@Listeners(ExtentListeners.class)
public class EditCourse extends BaseTests {

    @Test(priority = 6)
    public void editCourse() {

        System.out.println(CourseID);

        HashMap<String, String> map = new HashMap<String, String>();
        map.put("title", "edited ");
        map.put("description", "edited desc");

        Response response = requestSpec
                .body(map)
                .when()
                .patch("https://durjaya.engagedly.com/learning/v1/courses/" + CourseID)
                .then()
                .statusCode(200)
                .extract()
                .response();

        ExtentListeners.logToReport("Status Code: " + response.getStatusCode());
        ExtentListeners.logToReport("Response Body: " + response.getBody().asPrettyString());
}
}



