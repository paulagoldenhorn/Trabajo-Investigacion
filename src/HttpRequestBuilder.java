import java.util.LinkedHashMap;
import java.util.Map;

// Builder concreto que acumula los datos y produce una petición HTTP.
public class HttpRequestBuilder implements Builder {
    private String url;
    private HttpMethod method;
    private final Map<String, String> headers = new LinkedHashMap<>();
    private String body;

    @Override
    public void setUrl(String url) {
        this.url = url;
    }

    @Override
    public void setMethod(HttpMethod method) {
        this.method = method;
    }

    @Override
    public void addHeader(String name, String value) {
        headers.put(name, value);
    }

    @Override
    public void setBody(String body) {
        this.body = body;
    }

    public HttpRequest getResult() {
        return new HttpRequest(url, method, headers, body);
    }
}
