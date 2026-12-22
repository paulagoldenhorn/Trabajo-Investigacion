// Programa principal: ejecuta la demostración y es el único lugar donde se capturan excepciones.
public class Main {
    public static void main(String[] args) {
        notifyCustomer(new Customer("Pablo", "pablo@hotmail.com", "5491155550001"), "PK-001", "En camino");
        notifyCustomer(new Customer("Bautista", "bauti.gmail.com", "5491155550002"), "PK-002", "Preparando");
        notifyCustomer(new Customer("Catalina", "cata@outlook.com", "12345"), "PK-003", "Entregado");
    }

    private static void notifyCustomer(Customer customer, String packageCode, String status) {
        ShippingService shippingService = new ShippingService();

        try {
            shippingService.notifyStatus(new EmailNotifier(), customer, packageCode, status);
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + customer.name() + " por canal email: " + e.getMessage());
        }

        try {
            shippingService.notifyStatus(
                new WhatsAppAdapter(new WhatsAppSdk()),
                customer,
                packageCode,
                status
            );
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + customer.name() + " por canal WhatsApp: " + e.getMessage());
        } catch (IllegalStateException e) {
            System.out.println("[ERROR] " + customer.name() + " por canal WhatsApp: " + e.getMessage());
        }
    }
}