package com.reinathan.frontend.grid;

import com.reinathan.frontend.entity.Plant;

public class GridMap {

    public Plant[][] grid = new Plant[6][12];

    public boolean isEmpty(int gx, int gy) {
        if (gx < 0 || gx >= 12 || gy < 0 || gy >= 6) return false;
        return grid[gy][gx] == null;
    }

    public void placePlant(Plant p, int gx, int gy) {
        grid[gy][gx] = p;
    }

    public void removePlant(int gx, int gy) {
        grid[gy][gx] = null;
    }
}
