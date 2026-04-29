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

    @Test
    void testTurnOffPartialRange() {
        Grid grid = new Grid();
        
        // Turn on 100 lights (0,0 to 9,9)
        grid.turnOn(0, 0, 9, 9);
        
        // Turn off 4 lights in the corner (0,0 to 1,1)
        grid.turnOff(0, 0, 1, 1);
        
        // 100 - 4 = 96
        assertEquals(96, grid.countOnLights());
    }

    @Test
void testLargeRange() {
    Grid grid = new Grid();
    // Turn on a 100x100 area (10,000 lights)
    grid.turnOn(0, 0, 99, 99);
    assertEquals(10000, grid.countOnLights());
}

@Test
void testOutOfBoundsThrowsException() {
    Grid grid = new Grid();
    
    // We expect an IllegalArgumentException when coordinates are too high
    assertThrows(IllegalArgumentException.class, () -> {
        grid.turnOn(0, 0, 1500, 0);
    });
}
}


