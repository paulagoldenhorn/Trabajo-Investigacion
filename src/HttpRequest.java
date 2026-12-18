import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

// Producto que conserva los datos de una petición HTTP construida.
public class HttpRequest {
    private final String url;
    private final HttpMethod method;
    private final Map<String, String> headers;
    private final String body;

    public HttpRequest(String url, HttpMethod method, Map<String, String> headers, String body) {
        this.url = url;
        this.method = method;
        this.headers = Collections.unmodifiableMap(new LinkedHashMap<>(headers));
        this.body = body;
    }

    @Override
    public String toString() {
        return method + " " + url + "\n"
                + "Headers: " + headers + "\n"
                + "Body: " + (body == null ? "sin cuerpo" : body);
    }
}
