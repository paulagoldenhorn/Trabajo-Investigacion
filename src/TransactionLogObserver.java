// Simula el registro de creación y cambios de estado en el log.
public class TransactionLogObserver extends TransactionObserver {
    public TransactionLogObserver(TransactionSubject subject) {
        super(subject);
    }

    @Override
    void update() {
        if (observerState == null) {
            System.out.println(
                "[LOG] " + subject.getId()
                    + " | creación | estado: pendiente"
            );
        } else {
            System.out.println(
                "[LOG] " + subject.getId()
                    + " | estado anterior: " + observerState
                    + " | estado nuevo: " + subject.getStatus()
            );
        }
        observerState = subject.getStatus();
    }
}
