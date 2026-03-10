
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;


public class TemplateTask {

    private final static RestTemplate restTemplate = new RestTemplate();
    private final static String URL = "http://94.198.50.185:7081/api/users";
    private static String result = "";

    public static void main(String[] args) {

        ResponseEntity<String> responseEntity = restTemplate.getForEntity(URL, String.class);
        String sessionId = responseEntity.getHeaders().get("Set-Cookie").get(0).split(";")[0];

        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.setContentType(MediaType.APPLICATION_JSON);
        httpHeaders.set("Cookie", sessionId);

        User user = new User(3L,"James", "Brown", (byte) 30);
        HttpEntity<User> postRequest = new HttpEntity<>(user, httpHeaders);
        ResponseEntity<String> postResponse = restTemplate.exchange(URL, HttpMethod.POST,postRequest, String.class);
        result += postResponse.getBody();

        user.setName("Thomas");
        user.setLastName("Shelby");
        HttpEntity<User> putRequest = new HttpEntity<>(user, httpHeaders);
        ResponseEntity<String> putResponse = restTemplate.exchange(URL, HttpMethod.PUT, putRequest, String.class);
        result+=putResponse.getBody();

        HttpEntity<Void> deleteRequest = new HttpEntity<>(httpHeaders);
        ResponseEntity<String> deleteResponse = restTemplate.exchange(URL +"/3", HttpMethod.DELETE, deleteRequest, String.class);
        result+=deleteResponse.getBody();

        System.out.println(result);
        System.out.println(result.length());

    }
}
