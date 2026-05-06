package edu.curtin.oose2024s2.assignment2.model;

import edu.curtin.oose2024s2.assignment2.model.state.*;

public class Railway {
    private Town town1;
    private Town town2;
    private int constrDays = 4;
    private RailwayState state = new SingleConstructionState();

    // Constructor
    public Railway(Town pTown1, Town pTown2) {
        this.town1 = pTown1;
        this.town2 = pTown2;
    }

    // Getters and Setters
    public Town getTownA() {
        return town1;
    }

    public Town getTownB() {
        return town2;
    }

    public int getConstrDays() {
        return constrDays;
    }

    public void setConstrDays(int pDays) {
        this.constrDays = pDays;
    }

    public RailwayState getState() {
        return state;
    }

    public void setState(RailwayState state) {
        this.state = state;
    }
}
