package com.reinathan.frontend.factory;

import com.reinathan.frontend.entity.Runner;
import com.reinathan.frontend.entity.Tanker;
import com.reinathan.frontend.entity.Walker;
import com.reinathan.frontend.entity.Zombie;

public class ZombieFactory {

    public static Zombie createZombie(String type) {
        switch (type.toLowerCase()) {

            case "walker":
                return new Walker(randomRow());

            case "runner":
                return new Runner(randomRow());

            case "tanker":
                return new Tanker(randomRow());

            default:
                throw new IllegalArgumentException("Tipe Zombie tidak diketahui: " + type);
        }
    }

    private static float randomRow() {
        int row = (int)(Math.random() * 6);
        return row * 64;
    }
}
