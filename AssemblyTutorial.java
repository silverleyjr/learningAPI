import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpResponse.BodyHandlers;
import com.google.gson.Gson;

public class AssemblyTutorial {

	public static void main(String[] args) throws Exception {
		Transcript transcript = new Transcript();
		transcript.setAudio_url("https://bit.ly/3yxKEIY");
		Gson gson = new Gson();
		String jsonRequest = gson.toJson(transcript);

		System.out.printf(jsonRequest);
		HttpRequest postRequest = HttpRequest.newBuilder()
				.uri(new URI("https://api.assemblyai.com/v2/transcript"))
				.header("Authorization", "374c5863486a4138bf43be98cb9dd95d")
				.POST(BodyPublishers.ofString(jsonRequest))
				.build();

		HttpClient httpClient = HttpClient.newHttpClient();
		HttpResponse<String> postResponse = httpClient.send(postRequest, BodyHandlers.ofString());
		System.out.println(postResponse.body());

		transcript = gson.fromJson(postResponse.body(), Transcript.class);
		System.out.println(transcript.getId());

		HttpRequest getRequest = HttpRequest.newBuilder()
				.uri(new URI("https://api.assemblyai.com/v2/transcript/" + transcript.getId()))
				.header("Authorization", "374c5863486a4138bf43be98cb9dd95d")
				.build();
		while (true) {
			HttpResponse<String> getResponse = httpClient.send(getRequest, BodyHandlers.ofString());
			transcript = gson.fromJson(getResponse.body(), Transcript.class);
			System.out.println(transcript.getStatus());
			if ("completed".equals(transcript.getStatus()) || "error".equals(transcript.getStatus())) {
				break;
			}
			Thread.sleep(1000);
		}
		System.out.println("a transcrição do seu audio foi completa");
		System.out.println(transcript.getText());
	}
}
