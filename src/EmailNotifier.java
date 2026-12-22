// Canal existente: implementa Notifier y envía por email (simulado por consola).
public class EmailNotifier implements Notifier {
    @Override
    public void send(Customer customer, String message) {
        if (!customer.email().contains("@")) {
            throw new IllegalArgumentException("Dirección de email inválida: " + customer.email());
        }
        System.out.println("[EMAIL] Para: " + customer.email() + " | " + message);
    }
}