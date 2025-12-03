package com.reinathan.frontend.pool;
import com.reinathan.frontend.entity.Plant;
import com.reinathan.frontend.factory.PlantFactory;

public class PlantPool extends ObjectPool <Plant>{

    private String type;

    public PlantPool(String type){
        this.type = type;
    }

    protected Plant create(){
        return PlantFactory.createPlant(type);
    }


    protected void reset (Plant p){

        p.health = p.maxHealth;
        p.gridX = 0;
        p.gridY = 0;
    }


}
