package com.example.project;
import java.util.function.BiConsumer;

public class Grid {
    private boolean[][] lights = new boolean[1000][1000];

    // The single source of truth for "how to loop"
    private void processRange(int x1, int y1, int x2, int y2, CoordinateAction action) {
        validateCoordinates(x1, y1, x2, y2);
        
        for (int i = x1; i <= x2; i++) {
            for (int j = y1; j <= y2; j++) {
                action.execute(i, j);
            }
        }
    }

    public void turnOn(int x1, int y1, int x2, int y2) {
        processRange(x1, y1, x2, y2, (x, y) -> lights[x][y] = true);
    }

    public void turnOff(int x1, int y1, int x2, int y2) {
        processRange(x1, y1, x2, y2, (x, y) -> lights[x][y] = false);
    }

    public void toggle(int x1, int y1, int x2, int y2) {
        processRange(x1, y1, x2, y2, (x, y) -> lights[x][y] = !lights[x][y]);
    }

    public int countOnLights() {
        int count = 0;
        // We could even use processRange here, but a standard loop is fine for counting
        for (int i = 0; i < 1000; i++) {
            for (int j = 0; j < 1000; j++) {
                if (lights[i][j]) count++;
            }
        }
        return count;
    }

    // A simple functional interface
    @FunctionalInterface
    interface CoordinateAction {
        void execute(int x, int y);
    }

    private void validateCoordinates(int x1, int y1, int x2, int y2) {
    if (x1 < 0 || x2 >= 1000 || y1 < 0 || y2 >= 1000) {
        throw new IllegalArgumentException("Coordinates must be between 0 and 999");
    }
    if (x1 > x2 || y1 > y2) {
        throw new IllegalArgumentException("Start coordinates cannot be greater than end coordinates");
    }
}

}