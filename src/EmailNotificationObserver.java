// Simula la notificación por email de cada evento de transacción.
public class EmailNotificationObserver extends TransactionObserver {
    public EmailNotificationObserver(TransactionSubject subject) {
        super(subject);
    }

    @Override
    void update() {
        System.out.println(
            "[EMAIL] " + subject.getId()
                + " | " + subject.getUserEmail()
                + " | " + subject.getAmount().toPlainString()
                + " | " + subject.getStatus()
        );
        observerState = subject.getStatus();
    }
}
