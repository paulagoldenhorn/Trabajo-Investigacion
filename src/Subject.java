import java.util.ArrayList;
import java.util.List;

// Mantiene la lista de observadores y coordina la notificación de eventos.
public abstract class Subject {
    private final List<TransactionObserver> observers = new ArrayList<>();

    public void attach(TransactionObserver observer) {
        observers.add(observer);
    }

    protected void notifyObservers() {
        for (TransactionObserver observer : observers) {
            observer.update();
        }
    }
}
