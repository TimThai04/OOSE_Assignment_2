package edu.curtin.oose2024s2.assignment2.model;

import java.util.*;

import edu.curtin.oose2024s2.assignment2.model.state.DualConstructionState;
import edu.curtin.oose2024s2.assignment2.model.state.SingleConstructionState;

public class CivilisationObserver implements NewDayObserver {
    @Override
    public void update(Civilisation civilisation) {
        Map<String, Town> towns = civilisation.getTowns();
        Map<String, Railway> railways = civilisation.getRailways();
        int days = civilisation.getDays();

        updateStockpiledGoods(towns);
        updateRails(railways);
        transportGoods(days, towns);

        // Increment day number
        civilisation.nextDay();
    }

    // Produce goods for each town every new day
    public void updateStockpiledGoods(Map<String, Town> towns) {
        for (Map.Entry<String, Town> town : towns.entrySet()) {
            Town t = town.getValue();
            t.produceGoods();
        }
    }

    // Transport goods
    public void transportGoods(int day, Map<String, Town> towns) {
        for (Map.Entry<String, Town> town : towns.entrySet()) {
            Town t = town.getValue();

            t.transportGoods(day);
        }
    }

    // Perform daily changes on railways
    public void updateRails(Map<String, Railway> railways) {
        // Work on railways
        for (Map.Entry<String, Railway> rail : railways.entrySet()) {
            Railway r = rail.getValue();
            if (r.getState() instanceof SingleConstructionState || r.getState() instanceof DualConstructionState) {
                r.getState().constructionChange(r);
            }
        }
    }
}
