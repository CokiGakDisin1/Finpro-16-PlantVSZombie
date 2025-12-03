package com.reinathan.frontend.observer;
import com.reinathan.frontend.observer.EventType;
import com.reinathan.frontend.observer.Observer;

public interface Subject {
    void addObserver(Observer o);
    void removeObserver(Observer o);
    void notifyObservers(EventType e, Object... params);
}
