package com.reinathan.frontend.command;

import com.reinathan.frontend.entity.Plant;
import com.reinathan.frontend.factory.PlantFactory;
import com.reinathan.frontend.grid.GridMap;
import com.reinathan.frontend.manager.GameManager;

public class PlacePlantCommand implements Command {

    private String plantType;
    private int gridX, gridY;
    private GridMap grid;

    public PlacePlantCommand(String type, int gx, int gy, GridMap grid){
        this.plantType = type;
        this.gridX = gx;
        this.gridY = gy;
        this.grid = grid;
    }

    @Override
    public void execute() {
        GameManager gm = GameManager.getInstance();
        int cost = PlantFactory.getCost(plantType);
        if(gm.sunPoints < cost) return;
        if(!grid.isEmpty(gridX,gridY)) return;

        Plant p = PlantFactory.createPlant(plantType);
        gm.sunPoints -= cost;
        grid.placePlant(p, gridX, gridY);
        gm.plants.add(p);
    }
}
