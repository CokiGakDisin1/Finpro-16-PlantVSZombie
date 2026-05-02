package com.reinathan.frontend.Observer;

public interface Observer {
    void onNotify(EventType event, Object... params);
}
