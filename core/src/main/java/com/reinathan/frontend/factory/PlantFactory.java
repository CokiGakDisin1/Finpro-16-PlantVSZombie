package com.reinathan.frontend.factory;

import com.reinathan.frontend.entity.Peashooter;
import com.reinathan.frontend.entity.Plant;
import com.reinathan.frontend.entity.Sunflower;
import com.reinathan.frontend.entity.Wallnut;

public class PlantFactory {

    public static Plant createPlant(String type){
        switch(type.toLowerCase()){
            case "peashooter":
                return new Peashooter();
            case "sunflower":
                return new Sunflower();
            case "wallnut":
                return new Wallnut();
            default:
                throw new IllegalArgumentException("Invalid plant type: " + type);
        }
    }

    public static int getCost(String type) {
        switch (type.toLowerCase()) {
            case "sunflower":
                return 50;
            case "peashooter":
                return 100;
            case "wallnut":
                return 50;
            default:
                return 9999;
        }
    }
}
