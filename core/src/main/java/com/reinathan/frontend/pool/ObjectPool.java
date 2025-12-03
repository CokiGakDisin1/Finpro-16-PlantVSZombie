package com.reinathan.frontend.pool;

import com.badlogic.gdx.utils.Array;

public abstract class ObjectPool<T> {
    private Array<T> free = new Array<>();
    private Array<T> used = new Array<>();

    protected abstract T create();
    protected abstract void reset(T obj);

    public T acquire() {
        T obj;
        if (free.size > 0) obj = free.pop();
        else obj = create();
        used.add(obj);
        return obj;
    }

    public void release(T obj) {
        reset(obj);
        used.removeValue(obj, true);
        free.add(obj);
    }
}

