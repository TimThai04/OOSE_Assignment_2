package edu.curtin.oose2024s2.assignment2.model;

public class TownFactory {
    public Town createTown(String pName, int pPopulation) {
        return new Town(pName, pPopulation);
    }
}
