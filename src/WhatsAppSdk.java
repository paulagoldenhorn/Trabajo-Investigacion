import java.util.Map;

// Adaptee: simula la librería externa incompatible con la interfaz Notifier.
public class WhatsAppSdk {
    public int sendTemplate(long phone, String templateId, Map<String, String> params) {
        if (Long.toString(phone).length() < 10) {
            return 400;
        }

        System.out.println(
            "[WHATSAPP] Teléfono: " + phone
                + " | Plantilla: " + templateId
                + " | Parámetros: " + params
        );
        return 200;
    }
}
