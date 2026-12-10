package mate.academy;

import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class EventManager {
    private final CopyOnWriteArrayList<EventListener> eventListeners = new CopyOnWriteArrayList<>();
    private final ExecutorService executor = Executors.newCachedThreadPool();

    public void registerListener(EventListener listener) {
        Objects.requireNonNull(listener);
        eventListeners.addIfAbsent(listener);
    }

    public void deregisterListener(EventListener listener) {
        Objects.requireNonNull(listener);
        eventListeners.remove(listener);
    }

    public void notifyEvent(Event event) {
        Objects.requireNonNull(event);
        for (EventListener eventListener : eventListeners) {
            executor.submit(() -> eventListener.onEvent(event));
        }
    }

    public void shutdown() {
        executor.shutdown();
    }
}
