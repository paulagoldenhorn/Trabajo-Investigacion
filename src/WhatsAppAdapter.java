import java.util.HashMap;
import java.util.Map;

// Adapter: convierte la interfaz Notifier a la interfaz del WhatsAppSdk.
public class WhatsAppAdapter implements Notifier {
    private final WhatsAppSdk whatsAppSdk;

    public WhatsAppAdapter(WhatsAppSdk whatsAppSdk) {
        this.whatsAppSdk = whatsAppSdk;
    }

    @Override
    public void send(Customer customer, String message) {
        long phone = Long.parseLong(customer.phone());
        Map<String, String> params = new HashMap<>();
        params.put("message", message);

        int code = whatsAppSdk.sendTemplate(phone, "package_status", params);
        if (code != 200) {
            throw new IllegalStateException("Código de error del proveedor: " + code);
        }
    }
}
