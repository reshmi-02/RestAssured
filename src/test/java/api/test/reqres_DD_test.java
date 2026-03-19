package api.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.UserEndpoints;
import api.payload.UserPayload;
import api.utilities.Dataproviders;
import io.restassured.response.Response;

public class reqres_DD_test {

	
	@Test(priority = 1,dataProviderClass = Dataproviders.class,dataProvider ="getAllData")
	public void updateUser(String name , String job) {
		
		UserPayload payload = new UserPayload();
		payload.setName(name);
		payload.setJob(job);
		
		Response response = UserEndpoints.updateUser(payload.getName(), payload.getJob());
		
		String username = response.jsonPath().getString("name");
		String userjob = response.jsonPath().getString("job");
		String updatedTime = response.jsonPath().getString("updatedAt");

		Assert.assertNotNull(updatedTime);
		Assert.assertEquals(username,payload.getName() );
		Assert.assertEquals(userjob, payload.getJob());
		Assert.assertEquals(response.statusCode(), 200);
		
	}
	
	
	
}
