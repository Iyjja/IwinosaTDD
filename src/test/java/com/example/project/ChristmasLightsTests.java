package com.example.project;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;


class LightsTest {
    @Test
    void GridHasNoLightsTest() {

        Grid grid = new Grid(); 
        
        int count = grid.countOnLights();
    
        assertEquals(0, count, "A new grid should have 0 lights turned on.");
    }
    @Test
    void testTurnOnSingleLight(){
        Grid grid = new Grid();
        grid.turnOn(0, 0, 0, 0);

        assertEquals(1, grid.countOnLights());
    }

    @Test
void testToggleSwitchesLightState() {
    Grid grid = new Grid();
    
    // 1. Toggle it ON
    grid.toggle(0, 0, 0, 0);
    assertEquals(1, grid.countOnLights(), "Toggling an OFF light should turn it ON");

    // 2. Toggle it OFF
    grid.toggle(0, 0, 0, 0);
    assertEquals(0, grid.countOnLights(), "Toggling an ON light should turn it OFF");
}
}


