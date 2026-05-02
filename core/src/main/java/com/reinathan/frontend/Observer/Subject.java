package com.reinathan.frontend.Observer;

public interface Subject {
    void addObserver(Observer observer);
    void removeObserver(Observer observer);
    void notifyObservers(EventType event, Object... params);
}
