import java.util.ArrayList;
import java.util.List;

class ObserverWithLambdaDemo {
    public static void main(String[] args) {
        List<Runnable> listeners = new ArrayList<>();
        listeners.add(() -> System.out.println("Listener 1"));
        listeners.add(() -> System.out.println("Listener 2"));
        for (Runnable listener : listeners) {
            listener.run();
        }
    }
}