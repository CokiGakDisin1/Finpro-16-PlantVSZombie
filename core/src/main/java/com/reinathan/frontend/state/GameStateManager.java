package com.reinathan.frontend.state;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.Stack;

public class GameStateManager {

    private static GameStateManager instance;
    private Stack<GameState> states;

    private GameStateManager() {
        states = new Stack<>();
    }

    public static GameStateManager getInstance() {
        if (instance == null)
            instance = new GameStateManager();
        return instance;
    }

    public void push(GameState state) {
        states.push(state);
    }

    public void pop() {
        states.pop().dispose();
    }

    public void set(GameState state) {
        states.pop().dispose();
        states.push(state);
    }

    public void update(float dt) {
        if (!states.isEmpty())
            states.peek().update(dt);
    }

    public void render(SpriteBatch batch) {
        if (!states.isEmpty())
            states.peek().render(batch);
    }
}
