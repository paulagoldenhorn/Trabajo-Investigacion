// Director que depende solo de Builder y añade tipos futuros mediante nuevos métodos de construcción.
public class Director {
    public void constructGETRequest(Builder builder) {
        builder.setUrl("https://api.example.com/users");
        builder.setMethod(HttpMethod.GET);
        builder.addHeader("Accept", "application/json");
    }

    public void constructPOSTRequest(Builder builder) {
        builder.setUrl("https://api.example.com/users");
        builder.setMethod(HttpMethod.POST);
        builder.addHeader("Content-Type", "application/json");
        builder.setBody("{\"name\": \"Camila\", \"age\": 24, \"city\": \"Mar del Plata\"}");
    }
}
