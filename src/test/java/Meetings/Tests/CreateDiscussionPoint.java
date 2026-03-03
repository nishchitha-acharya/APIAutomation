package Meetings.Tests;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.Test;

import TestComponent.BaseTests;
import TestComponent.TestContext;
import io.restassured.response.Response;

public class CreateDiscussionPoint extends BaseTests {


    // ================= PAYLOAD BUILDER =================
	public Map<String, Object> buildMeetingPayload(String title)
	
	{
		 String sectionId = (String) TestContext.get("sectionId");
		 Map<String, Object> body = new HashMap<>();
		 body.put("title", title);
		 body.put("section_id", sectionId);
		 return body;
	}

	

    // ================= COMMON API METHOD =================

    public Response createDuscussionPoint(Map<String, Object> body) {
    	
        String meetingId = (String) TestContext.get("meetingId");
        return given()
                .spec(requestSpec)
                .body(body)
                .when()
                .post("https://durjaya.engagedly.com/calendar/v1/meetings/"+meetingId+"/discussion_points")
                .then()
                .extract().response();
       
    }

    // ================= TEST CASES =================

    @Test(priority = 5)
    public void create_discussion_point_with_MandatoryFields() {

      String title =
             "product update meeting " + System.currentTimeMillis();

        Response response =
        		createDuscussionPoint(buildMeetingPayload(title));

        response.then()
                .statusCode(201);
    String  discussionPointID=  response.path("id").toString();
    TestContext.set("discussionPointID", discussionPointID);
             
    }

    @Test(priority = 6)
    public void discussion_point_mandatoryField_Validation() {
    	 String title = " ";
        Response response =
        		createDuscussionPoint(buildMeetingPayload(title));

        response.then()
                .statusCode(422);
    }

    @Test(priority = 7)
    public void create_Discussion_point_with_SpecialCharacter() {

        String title = "!@#$%^&*(_++L;'.,/]&)_R123";
                

        Response response =
        		createDuscussionPoint(buildMeetingPayload(title));

        response.then()
                .statusCode(201)
                .body("title", equalTo(title));
               

       
    } 
}
