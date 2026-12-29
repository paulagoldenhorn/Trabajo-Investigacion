import java.math.BigDecimal;

// Ejecuta el escenario observable y concentra la asociación de acciones.
public class Main {
    private static TransactionSubject createTransaction(
        String id,
        String userEmail,
        String amount
    ) {
        TransactionSubject transaction =
            new TransactionSubject(id, userEmail, new BigDecimal(amount));
        transaction.attach(new EmailNotificationObserver(transaction));
        transaction.attach(new TransactionLogObserver(transaction));
        return transaction;
    }

    private static void changeStatus(
        TransactionSubject transaction,
        TransactionStatus newStatus
    ) {
        try {
            transaction.changeStatus(newStatus);
        } catch (IllegalStateException exception) {
            System.out.println(exception.getMessage());
        }
    }

    public static void main(String[] args) {
        TransactionSubject tx1 =
            createTransaction("TX-001", "ana@example.com", "1250.00");
        System.out.println("Crear TX-001");
        tx1.register();
        System.out.println("Confirmar TX-001");
        changeStatus(tx1, TransactionStatus.CONFIRMED);

        TransactionSubject tx2 =
            createTransaction("TX-002", "bruno@example.com", "800.50");
        System.out.println("Crear TX-002");
        tx2.register();
        System.out.println("Rechazar TX-002");
        changeStatus(tx2, TransactionStatus.REJECTED);

        System.out.println("Intentar expirar TX-001");
        changeStatus(tx1, TransactionStatus.EXPIRED);

        TransactionSubject tx3 =
            createTransaction("TX-003", "carla@example.com", "99.99");
        System.out.println("Crear TX-003");
        tx3.register();
        System.out.println("Expirar TX-003");
        changeStatus(tx3, TransactionStatus.EXPIRED);
    }
}
