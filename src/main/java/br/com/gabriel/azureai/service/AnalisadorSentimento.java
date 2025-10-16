package br.com.gabriel.azureai.service;

import java.net.URI;
import java.net.http.*;
import org.json.*;

public class AnalisadorSentimento {
    private static final String ENDPOINT = "https://text-ia.cognitiveservices.azure.com/";
    private static final String API_KEY = "9wtkg8Fj6wwM66yH9dD7p9iZSG5mU6PJ9PKXzvbyhDR0kjyYhdyEJQQJ99BJACBsN54XJ3w3AAAaACOG4jp6";

    public static JSONObject analisarTexto(String texto) throws Exception {
        String path = "text/analytics/v3.1/sentiment";

        String jsonBody = """
        {
            "documents": [
                { "id": "1", "language": "pt", "text": "%s" }
            ]
        }
        """.formatted(texto);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(ENDPOINT + path))
                .header("Ocp-Apim-Subscription-Key", API_KEY)
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                .build();

        HttpClient client = HttpClient.newHttpClient();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        return new JSONObject(response.body())
                .getJSONArray("documents")
                .getJSONObject(0);
    }
}
