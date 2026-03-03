package Meetings.Tests;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.Test;

import TestComponent.BaseTests;
import TestComponent.TestContext;
import io.restassured.response.Response;

public class EditRating extends BaseTests {

	
    // ================= PAYLOAD BUILDER =================
	public Map<String, Object> buildMeetingPayload(Integer responseCount , String comment)
	{
		
	

		 Map<String, Object> body = new HashMap<>();
		
		 body.put("response", responseCount);
		 body.put("comment", comment);
		 return body;
	}

	

    // ================= COMMON API METHOD =================

    public Response editRatings(Map<String, Object> body) {
    	String ratingId = (String) TestContext.get("ratingId");
    	System.out.println("Rating ID from context: " + ratingId);
        return given()
                .spec(requestSpec)
                .body(body)
                .when()
                .patch("https://durjaya.engagedly.com/calendar/v1/meetings/ratings/"+ratingId)
                .then()
                .extract().response();
       
    }

    // ================= TEST CASES =================

    @Test(priority = 24)
    public void edit_rating_rating() {

      String comment =
             "Meeting was good edited";
      Integer Value =5;

        Response response =
        		editRatings(buildMeetingPayload(Value, comment));

        response.then()
                .statusCode(200);
   
    }

   
}

