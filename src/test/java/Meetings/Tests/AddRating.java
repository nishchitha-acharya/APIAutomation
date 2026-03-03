package Meetings.Tests;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.Test;

import TestComponent.BaseTests;
import TestComponent.TestContext;
import io.restassured.response.Response;

public class AddRating extends BaseTests {


    // ================= PAYLOAD BUILDER =================
	public Map<String, Object> buildMeetingPayload(Integer responseCount , String comment)
	{
		 String meetingId = (String) TestContext.get("meetingId");
		 Map<String, Object> body = new HashMap<>();
		 body.put("meeting_id", meetingId);
		 body.put("response", responseCount);
		 body.put("comment", comment);
		 return body;
	}

	

    // ================= COMMON API METHOD =================

    public Response AddRatings(Map<String, Object> body) {
        return given()
                .spec(requestSpec)
                .body(body)
                .when()
                .post("https://durjaya.engagedly.com/calendar/v1/meetings/ratings")
                .then()
                .extract().response();
       
    }

    // ================= TEST CASES =================

    @Test(priority = 23)
    public void add_rating() {

      String comment =
             "Meeting was good";
      Integer Value = 1;

        Response response =
        		AddRatings(buildMeetingPayload(Value, comment));

        response.then()
                .statusCode(201);
     String ratingId=  response.path("id").toString();
     System.out.println(ratingId);
     TestContext.set("ratingId", ratingId);
             
    }

   
}

