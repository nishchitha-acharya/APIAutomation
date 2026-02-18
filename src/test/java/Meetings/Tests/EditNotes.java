package Meetings.Tests;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.Test;

import TestComponent.BaseTests;
import io.restassured.response.Response;

public class EditNotes extends BaseTests {


    // ================= PAYLOAD BUILDER =================
	public Map<String, Object> buildMeetingPayload(String title)
	{
		 Map<String, Object> body = new HashMap<>();
		 body.put("content", title);
		 body.put("discussion_point_id", discussionPointID);
		 body.put("publish_content", true);
		 body.put("private", false);
		 
		 
		return body;
	}

	

    // ================= COMMON API METHOD =================

    public Response createNotes(Map<String, Object> body) {
        return given()
                .spec(requestSpec)
                .body(body)
                .when()
                .patch("https://durjaya.engagedly.com/calendar/v1/meetings/notes/"+noteId)
                .then()
                .extract().response();
    }

    // ================= TEST CASES =================

    @Test(priority = 15)
    public void create_Note_with_MandatoryFields() {

      String title =
             "product update meeting " + System.currentTimeMillis();

        Response response =
        		createNotes(buildMeetingPayload(title));

        response.then()
                .statusCode(200);
             
    }

    @Test(priority = 16)
    public void mandatoryField_Validation() {
    	 String title = " ";
        Response response =
        		createNotes(buildMeetingPayload(title));

        response.then()
                .statusCode(200);
    }

    @Test(priority = 17)
    public void create_Note_with_SpecialCharacter() {

        String title = "!@#$%^&*(_++L;'.,/]&)_R123";
                

        Response response =
        		createNotes(buildMeetingPayload(title));

        response.then()
                .statusCode(200)
                .body("content", equalTo(title));
               

           } 
}
