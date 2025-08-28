package ssl;

import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.client5.http.impl.io.PoolingHttpClientConnectionManagerBuilder;
import org.apache.hc.client5.http.io.HttpClientConnectionManager;
import org.apache.hc.client5.http.ssl.DefaultClientTlsStrategy;
import org.apache.hc.client5.http.ssl.TlsSocketStrategy;
import org.apache.hc.core5.ssl.SSLContexts;

import javax.net.ssl.SSLContext;

public class HttpClient5MigratedHttpClientManager {
    public void create() {
        SSLContext sslContext = SSLContexts.createDefault();
        TlsSocketStrategy tlsSocketStrategy = new DefaultClientTlsStrategy(sslContext);
        HttpClientConnectionManager cm = PoolingHttpClientConnectionManagerBuilder.create().setTlsSocketStrategy(tlsSocketStrategy).build();
        HttpClients.custom().setConnectionManager(cm).build();
    }
}