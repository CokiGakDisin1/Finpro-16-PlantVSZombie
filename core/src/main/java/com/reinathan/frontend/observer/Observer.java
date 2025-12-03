package com.reinathan.frontend.observer;

public interface Observer {
    void onNotify(EventType event, Object... params);
}
