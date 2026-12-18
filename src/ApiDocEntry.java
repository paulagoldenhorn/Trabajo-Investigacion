import java.util.Collections;
import java.util.List;

// Producto que representa la documentación JSON de una petición.
public class ApiDocEntry {
    private final String endpoint;
    private final HttpMethod method;
    private final List<String> requiredHeaders;
    private final String bodyExample;

    public ApiDocEntry(String endpoint, HttpMethod method, List<String> requiredHeaders, String bodyExample) {
        this.endpoint = endpoint;
        this.method = method;
        this.requiredHeaders = Collections.unmodifiableList(new java.util.ArrayList<>(requiredHeaders));
        this.bodyExample = bodyExample;
    }

    @Override
    public String toString() {
        StringBuilder headersJson = new StringBuilder("[");
        for (int i = 0; i < requiredHeaders.size(); i++) {
            if (i > 0) {
                headersJson.append(",");
            }
            headersJson.append("\"").append(escapeJson(requiredHeaders.get(i))).append("\"");
        }
        headersJson.append("]");

        String bodyJson = bodyExample == null
                ? "null"
                : "\"" + escapeJson(bodyExample) + "\"";

        return "{\"endpoint\":\"" + escapeJson(endpoint) + "\","
                + "\"method\":\"" + method + "\","
                + "\"requiredHeaders\":" + headersJson + ","
                + "\"bodyExample\":" + bodyJson + "}";
    }

    private static String escapeJson(String value) {
        StringBuilder escaped = new StringBuilder();
        for (int i = 0; i < value.length(); i++) {
            char ch = value.charAt(i);
            switch (ch) {
                case '"':
                    escaped.append("\\\"");
                    break;
                case '\\':
                    escaped.append("\\\\");
                    break;
                case '\b':
                    escaped.append("\\b");
                    break;
                case '\f':
                    escaped.append("\\f");
                    break;
                case '\n':
                    escaped.append("\\n");
                    break;
                case '\r':
                    escaped.append("\\r");
                    break;
                case '\t':
                    escaped.append("\\t");
                    break;
                default:
                    if (ch <= 0x001F) {
                        escaped.append(String.format("\\u%04x", (int) ch));
                    } else {
                        escaped.append(ch);
                    }
            }
        }
        return escaped.toString();
    }
}
