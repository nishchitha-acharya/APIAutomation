package Meetings.Tests;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.Test;

import TestComponent.BaseTests;
import TestComponent.TestContext;
import io.restassured.response.Response;

public class EditDiscussionPoint extends BaseTests {


    // ================= PAYLOAD BUILDER =================
	public Map<String, Object> buildMeetingPayload(String title)
	{
		 Map<String, Object> body = new HashMap<>();
		 body.put("title", title);
		return body;
	}

	

    // ================= COMMON API METHOD =================

    public Response editDiscussionPoint(Map<String, Object> body) {
    	
    	String discussionPointID = (String) TestContext.get("discussionPointID");
    	String sectionId = (String) TestContext.get("sectionId");
    	 String meetingId = (String) TestContext.get("meetingId");

        return given()
                .spec(requestSpec)
                .body(body)
                .when()
                .patch("https://durjaya.engagedly.com/calendar/v1/meetings/"+meetingId+"/sections/"+sectionId+"/discussion_points/"+discussionPointID)
                .then()
                .extract().response();
    }

    // ================= TEST CASES =================

    @Test(priority = 8)
    public void edit_discussionPoint_with_MandatoryFields() {

      String title =
             "product update meeting " + System.currentTimeMillis();

        Response response =
        		editDiscussionPoint(buildMeetingPayload(title));

        response.then()
                .statusCode(200);
             
    }

    @Test(priority = 9)
    public void edit_discussionPoint_mandatoryField_Validation() {
    	 String title = " ";
        Response response =
        		editDiscussionPoint(buildMeetingPayload(title));

        response.then()
                .statusCode(422);
    }

    @Test(priority = 10)
    public void edit_DiscussionPoint_with_SpecialCharacter() {

        String title = "!@#$%^&*(_++L;'.,/]&)_R123";
                

        Response response =
        		editDiscussionPoint(buildMeetingPayload(title));

        response.then()
                .statusCode(200)
                .body("title", equalTo(title));
               
    } 
}

