package ssl;

import org.junit.jupiter.api.Test;

public class HttpClient5MigratedHttpClientManagerTest {
    @Test
    public void createHttpClient() {
        HttpClient5MigratedHttpClientManager httpClientManager = new HttpClient5MigratedHttpClientManager();
        httpClientManager.create();
    }
}
