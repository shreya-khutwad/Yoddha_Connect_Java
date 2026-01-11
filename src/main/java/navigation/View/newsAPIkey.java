package navigation.View;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class newsAPIkey {

  private static final String API_KEY = "d75ac6fe77344f2b9bffcd9091a3229b"; // replace with your key

  public static JsonNode getTopHeadlines() throws Exception {
    String url = "https://newsapi.org/v2/top-headlines?country=in&apiKey=" + API_KEY;

    HttpClient client = HttpClient.newHttpClient();
    HttpRequest request = HttpRequest.newBuilder()
        .uri(URI.create(url))
        .build();

    HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

    ObjectMapper mapper = new ObjectMapper();
    JsonNode json = mapper.readTree(response.body());
    return json.get("articles"); // this is an array of news articles
  }

  public static void main(String[] args) throws Exception {
    JsonNode articles = getTopHeadlines();
    for (JsonNode article : articles) {
      System.out.println("Title: " + article.get("title").asText());
      System.out.println("Description: " + article.get("description").asText(""));
      System.out.println("URL: " + article.get("url").asText());
      System.out.println("Image: " + article.get("urlToImage").asText(""));
      System.out.println("=====================================");
    }
  }
}
