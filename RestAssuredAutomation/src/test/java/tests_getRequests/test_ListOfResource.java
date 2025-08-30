package tests_getRequests;

import io.restassured.response.Response;
import static io.restassured.RestAssured.get;
import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;


public class test_ListOfResource {
	@Test
	public void testListOfResource_01() {
		//RestAssured.get();
		Response response = get("https://reqres.in/api/unknown");

		System.out.println(response.getHeader("content-type"));
		System.out.println(response.statusCode());
		System.out.println(response.getStatusLine());
		System.out.println(response.getTime());
		System.out.println(response.getBody());
	}

	public void testListResource_02() {
		baseURI = "https://reqres.in/api";
		given()
		.header("x-api-key", "reqres-free-v1")
		.get("/unknown")
		.then()
		.statusCode(202)
		.log().all();
	}

}
