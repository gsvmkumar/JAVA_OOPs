/*
Theory: Observer notifies all registered dependents when state changes.
Why it exists: to decouple event producers from consumers.
Real-world example: a stock price feed notifies investors.
Expected output:
Notifying 2 investors
Investor A received update
Investor B received update
Memory explanation: the subject stores observer references on the heap until they are removed.
Common mistake: never removing observers.
Best practice: keep update logic lightweight.
Interview questions: What problem does observer solve?
*/
import java.util.ArrayList;
import java.util.List;

interface InvestorObserver {
    void update(String message);
}

class StockExchange {
    private final List<InvestorObserver> observers = new ArrayList<>();

    void subscribe(InvestorObserver observer) {
        observers.add(observer);
    }

    void notifyAllObservers(String message) {
        System.out.println("Notifying " + observers.size() + " investors");
        for (InvestorObserver observer : observers) {
            observer.update(message);
        }
    }
}

class Investor implements InvestorObserver {
    private final String name;

    Investor(String name) {
        this.name = name;
    }

    @Override
    public void update(String message) {
        System.out.println(name + " received update");
    }
}

class ObserverDemo {
    public static void main(String[] args) {
        StockExchange exchange = new StockExchange();
        exchange.subscribe(new Investor("Investor A"));
        exchange.subscribe(new Investor("Investor B"));
        exchange.notifyAllObservers("Stock price changed");
    }
}