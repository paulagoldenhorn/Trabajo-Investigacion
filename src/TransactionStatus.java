// Representa los estados del ciclo de vida de una transacción.
public enum TransactionStatus {
    PENDING("pendiente"),
    CONFIRMED("confirmada"),
    REJECTED("rechazada"),
    EXPIRED("expirada");

    private final String label;

    TransactionStatus(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    @Override
    public String toString() {
        return label;
    }
}
