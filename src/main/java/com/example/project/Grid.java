package com.example.project;

public class Grid {
    // 1000x1000 grid (defaults to false/off)
    private boolean[][] lights = new boolean[1000][1000];

    public void turnOn(int x1, int y1, int x2, int y2) {
        for (int i = x1; i <= x2; i++) {
            for (int j = y1; j <= y2; j++) {
                lights[i][j] = true;
            }
        }
    }

    public int countOnLights() {
        int count = 0;
        for (int i = 0; i < 1000; i++) {
            for (int j = 0; j < 1000; j++) {
                if (lights[i][j]) count++;
            }
        }
        return count;
    }

    public void toggle(int x1, int y1, int x2, int y2) {
    for (int i = x1; i <= x2; i++) {
        for (int j = y1; j <= y2; j++) {
            // Flip the current state
            lights[i][j] = !lights[i][j];
        }
    }
}

public void turnOff(int x1, int y1, int x2, int y2) {
    for (int i = x1; i <= x2; i++) {
        for (int j = y1; j <= y2; j++) {
            lights[i][j] = false;
        }
    }
}
}