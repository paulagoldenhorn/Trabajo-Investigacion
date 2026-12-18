// Interfaz común de los pasos de armado; cada builder concreto puede producir su propio producto y conserva la obtención del resultado.
public interface Builder {
    void setUrl(String url);
    void setMethod(HttpMethod method);
    void addHeader(String name, String value);
    void setBody(String body);
}
