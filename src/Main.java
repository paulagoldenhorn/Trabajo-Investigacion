// Cliente que usa el Director y builders concretos nuevos para mostrar cada representación.
public class Main {
    public static void main(String[] args) {
        Director director = new Director();

        HttpRequestBuilder getRequestBuilder = new HttpRequestBuilder();
        ApiDocBuilder getDocBuilder = new ApiDocBuilder();
        director.constructGETRequest(getRequestBuilder);
        director.constructGETRequest(getDocBuilder);

        System.out.println("=== Petición GET ===");
        System.out.println(getRequestBuilder.getResult());
        System.out.println(getDocBuilder.getResult());

        HttpRequestBuilder postRequestBuilder = new HttpRequestBuilder();
        ApiDocBuilder postDocBuilder = new ApiDocBuilder();
        director.constructPOSTRequest(postRequestBuilder);
        director.constructPOSTRequest(postDocBuilder);

        System.out.println("=== Petición POST ===");
        System.out.println(postRequestBuilder.getResult());
        System.out.println(postDocBuilder.getResult());
    }
}
