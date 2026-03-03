
package Meetings.Tests;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import org.testng.annotations.Test;

import TestComponent.BaseTests;
import TestComponent.TestContext;
import io.restassured.response.Response;

public class EditSection extends BaseTests {

    // ================= DATE METHOD =================

    // ================= PAYLOAD BUILDER =================

    public Map<String, Object> buildMeetingPayload(String title) {

       

        Map<String, Object> body = new HashMap<>();

        body.put("title", title);
        return body;
    }

    // ================= COMMON API METHOD =================

    public Response EditSections(Map<String, Object> body) {
    	
    	
    	 String sectionId = (String) TestContext.get("sectionId");
    	 String meetingId = (String) TestContext.get("meetingId");
         return  given()
                .spec(requestSpec)
                .body(body)
                .when()
                .patch("https://durjaya.engagedly.com/calendar/v1/meetings/"+meetingId+"/sections/"+sectionId)
                .then()
                .extract().response();
    }

    // ================= TEST CASES =================

    @Test(priority = 21)
    public void edit_Section_with_MandatoryFields() {

        String sectionTitle =
                "product update meeting " + System.currentTimeMillis();

        Response response =
        		EditSections(buildMeetingPayload(sectionTitle));

         response.then()
                .statusCode(200)
                .body("title", equalTo( sectionTitle));
            
    }
}

   