package com.reinathan.frontend.state;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import java.util.Stack;

public class GameStateManager {

    private Stack<GameState> states = new Stack<>();

    public void push(GameState state) {
        states.push(state);
    }

    public void pop() {
        states.pop().dispose(); // cleanup memory
    }

    public void set(GameState state) {
        states.pop().dispose();
        states.push(state); // replace the current state
    }

    public void update(float dt) {
        states.peek().update(dt); // only top state runs
    }

    public void render(SpriteBatch batch) {
        states.peek().render(batch);
    }
}
