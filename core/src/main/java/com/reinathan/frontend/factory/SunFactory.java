package com.reinathan.frontend.factory;

import com.badlogic.gdx.Gdx;
import com.reinathan.frontend.entity.Sun;

public class SunFactory {

    public static Sun createSun(float tileX) {
        float startX = tileX * 64 + 20;
        float startY = Gdx.graphics.getHeight();

        return new Sun(startX, startY);
    }
}

