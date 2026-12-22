// Target: interfaz que la aplicación usa para enviar notificaciones.
public interface Notifier {
    void send(Customer customer, String message);
}