package edu.curtin.oose2024s2.assignment2.model;

public class RailwayFactory {
    public Railway createRailway(Town pTown1, Town pTown2) {
        return new Railway(pTown1, pTown2);
    }
}
