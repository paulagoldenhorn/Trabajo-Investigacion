import java.math.BigDecimal;

// Es el sujeto concreto que valida y publica eventos del ciclo de vida.
public class TransactionSubject extends Subject {
    private final String id;
    private final String userEmail;
    private final BigDecimal amount;
    private TransactionStatus status;

    public TransactionSubject(String id, String userEmail, BigDecimal amount) {
        this.id = id;
        this.userEmail = userEmail;
        this.amount = amount;
        this.status = null;
    }

    public String getId() {
        return id;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public void register() {
        if (status != null) {
            throw new IllegalStateException(
                id + ": la transacción ya fue registrada"
            );
        }

        status = TransactionStatus.PENDING;
        notifyObservers();
    }

    public void changeStatus(TransactionStatus newStatus) {
        if (status == null) {
            throw new IllegalStateException(
                id + ": la transacción no está registrada"
            );
        }

        if (status != TransactionStatus.PENDING) {
            throw new IllegalStateException(
                id + ": no se puede cambiar una transacción que ya está " + status
            );
        }

        if (newStatus == null
            || newStatus == TransactionStatus.PENDING) {
            throw new IllegalStateException(
                id + ": solo se permite pasar de pendiente a confirmada, rechazada o expirada"
            );
        }

        status = newStatus;
        notifyObservers();
    }
}
