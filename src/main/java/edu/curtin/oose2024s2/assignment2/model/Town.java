package edu.curtin.oose2024s2.assignment2.model;

import java.util.*;

import edu.curtin.oose2024s2.assignment2.model.state.*;

public class Town {
    private String name;
    private int population;
    private int stockpiledGoods;
    private Map<String, Railway> railways = new HashMap<>();

    // Constructor
    public Town(String pName, int pPopulation) {
        name = pName;
        population = pPopulation;
        stockpiledGoods = 0;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public int getPopulation() {
        return population;
    }

    public void setPopulation(int pPopulation) {
        if (pPopulation >= 0) {
            population = pPopulation;
        }
    }

    public int getStockpiledGoods() {
        return stockpiledGoods;
    }

    public void addRailway(String key, Railway rail) {
        railways.put(key, rail);
    }

    public Map<String, Railway> getRailways() {
        return railways;
    }

    public void produceGoods() {
        stockpiledGoods += population;
    }

    public int countSingleRail() {
        int count = 0;
        for (Map.Entry<String, Railway> r : railways.entrySet()) {
            Railway rail = r.getValue();

            if (rail.getState() instanceof SingleTrackState) {
                count++;
            }
        }

        return count;
    }

    public int countDualRail() {
        int count = 0;
        for (Map.Entry<String, Railway> r : railways.entrySet()) {
            Railway rail = r.getValue();

            if (rail.getState() instanceof DualTrackState) {
                count++;
            }
        }
        return count;
    }

    public int getTransportedGoods(int day) {
        int currentStockPile = stockpiledGoods;
        int goodsCount = 0;
        for (Map.Entry<String, Railway> r : railways.entrySet()) {
            Railway rail = r.getValue();

            // Single Track or Rail Duplication
            // If the day is even and the first town listed match
            if (rail.getState() instanceof SingleTrackState || rail.getState() instanceof DualConstructionState) {
                // Town A sends goods when the day is even
                if (day % 2 == 0 && name.equals(rail.getTownA().getName())) {
                    if (currentStockPile > 100) {
                        goodsCount = goodsCount + 100;
                        currentStockPile = currentStockPile - 100;
                    } else {
                        goodsCount = goodsCount + currentStockPile;
                        currentStockPile = 0;
                    }
                }

                // Town B sends goods when the day is odd
                if (day % 2 == 1 && name.equals(rail.getTownB().getName())) {
                    if (currentStockPile > 100) {
                        goodsCount = goodsCount + 100;
                        currentStockPile = currentStockPile - 100;
                    } else {
                        goodsCount = goodsCount + currentStockPile;
                        currentStockPile = 0;
                    }
                }
            }

            // Dual Track
            if (rail.getState() instanceof DualTrackState) {
                if (currentStockPile > 100) {
                    goodsCount = goodsCount + 100;
                    currentStockPile = currentStockPile - 100;
                } else {
                    goodsCount = goodsCount + currentStockPile;
                    currentStockPile = 0;
                }
            }
        }
        return goodsCount;
    }

    public void transportGoods(int day) {
        stockpiledGoods -= getTransportedGoods(day);
    }
}
