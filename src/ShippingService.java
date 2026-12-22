// Client: arma el mensaje y lo envía a través de Notifier, sin conocer el canal.
public class ShippingService {
    public void notifyStatus(Notifier notifier, Customer customer, String packageCode, String status) {
        notifier.send(customer, "Hola " + customer.name() + ", tu paquete " + packageCode + " está: " + status);
    }
}