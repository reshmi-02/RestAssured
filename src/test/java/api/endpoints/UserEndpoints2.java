package api.endpoints;

import static io.restassured.RestAssured.given;

import java.util.HashMap;
import java.util.ResourceBundle;

import io.restassured.response.Response;

public class UserEndpoints2 {
	
	public static ResourceBundle urls() {
		ResourceBundle bundle = ResourceBundle.getBundle("routes"); //just mention the property file name only 
		return bundle;
	}
	
	public static Response getUser() {
		
		String get_url = urls().getString("get_url");
		
		Response response = given()
			.header("x-api-key",Routes.token)
		.when()
			.get(get_url);
		
		return response;
	}
	
	
	public static Response createUser(String email,String password) {
		String post_url = urls().getString("post_url");
		
		HashMap< String, String> data = new HashMap<String, String>();
		data.put("email", email);
		data.put("password", password);
		
		Response response = given()
			.header("x-api-key",Routes.token)
			.header("Content-Type","application/json")
			.body(data)
		.when()
			.post(post_url);
		
		return response;
		    
	}
	
	
	public static Response updateUser(String name,String job) {
		String update_url = urls().getString("update_url");
		
		
		HashMap< String, String> data = new HashMap<String, String>();
		data.put("name", name);
		data.put("job", job);
		
		Response response = given()
			.header("x-api-key",Routes.token)
			.header("Content-Type","application/json")
			.body(data)
		.when()
			.put(update_url);
		
		return response;
		
	}
	
	public static Response deleteUser() {
		
		String delete_url = urls().getString("delete_url");
		
		Response response = given()
				.header("x-api-key",Routes.token)
			.when()
				.delete(delete_url);
		
		return response;
	}

}
