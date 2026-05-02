package com.reinathan.frontend.Observer;

public class GridMapObserver implements Observer {
    private boolean[][] gridOccupancy;
    private int rows = 6;
    private int cols = 12;

    public GridMapObserver() {
        this.gridOccupancy = new boolean[rows][cols];
    }

    @Override
    public void onNotify(EventType event, Object... params) {
        if (event == EventType.PLANT_PLACED) {
            int x = (int) params[0];
            int y = (int) params[1];
            if (isValid(x, y)) {
                gridOccupancy[y][x] = true;
            }
        } else if (event == EventType.PLANT_REMOVED) {
            int x = (int) params[0];
            int y = (int) params[1];
            if (isValid(x, y)) {
                gridOccupancy[y][x] = false;
                System.out.println("BERHASIL MENGHAPUS");
            }
        }
    }

    private boolean isValid(int x, int y) {
        return x >= 0 && x < cols && y >= 0 && y < rows;
    }

    public boolean isOccupied(int x, int y) {
        if (isValid(x, y)) {
            return gridOccupancy[y][x];
        }
        return true;
    }
}
