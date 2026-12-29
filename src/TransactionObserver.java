// Define una acción extensible asociada a un TransactionSubject.
public abstract class TransactionObserver {
    protected final TransactionSubject subject;
    protected TransactionStatus observerState;

    protected TransactionObserver(TransactionSubject subject) {
        this.subject = subject;
        this.observerState = null;
    }

    abstract void update();
}
