package com.reinathan.frontend.command;

import com.reinathan.frontend.entity.Plant;
import com.reinathan.frontend.grid.GridMap;
import com.reinathan.frontend.manager.GameManager;

public class RemovePlantCommand implements Command {

    private int gx, gy;
    private GridMap grid;

    public RemovePlantCommand(int gx, int gy, GridMap grid) {
        this.gx = gx;
        this.gy = gy;
        this.grid = grid;
    }

    @Override
    public void execute() {
        Plant p = grid.grid[gy][gx];
        if (p != null) {
            grid.removePlant(gx, gy);
            GameManager.getInstance().plants.removeValue(p, true);
        }
    }
}
