import java.util.ArrayList;
import java.util.List;

// Builder concreto que acumula datos de documentación y produce una entrada JSON.
public class ApiDocBuilder implements Builder {
    private String endpoint;
    private HttpMethod method;
    private final List<String> requiredHeaders = new ArrayList<>();
    private String bodyExample;

    @Override
    public void setUrl(String url) {
        this.endpoint = url;
    }

    @Override
    public void setMethod(HttpMethod method) {
        this.method = method;
    }

    @Override
    public void addHeader(String name, String value) {
        requiredHeaders.add(name);
    }

    @Override
    public void setBody(String body) {
        this.bodyExample = body;
    }

    public ApiDocEntry getResult() {
        return new ApiDocEntry(endpoint, method, requiredHeaders, bodyExample);
    }
}
