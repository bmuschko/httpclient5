import org.apache.http.ProtocolVersion;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;

import java.io.IOException;

public class HttpClient4StatusLine {
    public void getStatusLine() throws IOException {
        HttpGet httpGet = new HttpGet("https://moderne.io");
        CloseableHttpClient instance = HttpClientBuilder.create().build();
        CloseableHttpResponse response = instance.execute(httpGet);

        System.out.println("response.getStatusLine() :: " + response.getStatusLine());
        int statusCode = response.getStatusLine().getStatusCode();
        String reason = response.getStatusLine().getReasonPhrase();
        ProtocolVersion version = response.getStatusLine().getProtocolVersion();
    }
}
