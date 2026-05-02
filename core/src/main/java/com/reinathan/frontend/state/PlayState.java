package com.reinathan.frontend.state;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class PlayState {

    // private variable for dynamic difficulty
    // private variable untuk hitung waktu hidup

    public PlayState(GameStateManager gsm) {
        //super(gsm);
        // start easy
    }

    @Override
    public void update(float dt) {
        // track survival time (suppaya bisa ubah ke mode lebih susah setelah sekian detik)

        // update internal logic

        if (//sekian waktu dah lewat...) {
        // ganti jadi versi medium
    }

        if (//player tekan key escape...) {
    // pause game overlay
}

// update zombies,grid, dll.

