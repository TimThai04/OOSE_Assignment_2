package edu.curtin.oose2024s2.assignment2.view;

import edu.curtin.oose2024s2.assignment2.model.*;

import java.util.*;

public class ConsoleOutput implements MessageObserver {
    @Override
    public void update(Civilisation civilisation) {
        displaySummary(civilisation);
    }

    // Prints the messages received on the day
    public void displayMessage(String messages) {
        System.out.println(messages);
    }

    // Prints the summary
    public void displaySummary(Civilisation civilisation) {
        int day = civilisation.getDays();
        Map<String, Town> towns = civilisation.getTowns();
        for (Map.Entry<String, Town> town : towns.entrySet()) {
            Town t = town.getValue();
            int transportedGoods = t.getTransportedGoods(day);
            t.transportGoods(day);

            System.out.printf("%s p: %d rs: %d rd: %d gs: %d gt: %d\n", t.getName(), t.getPopulation(),
                    t.countSingleRail(),
                    t.countDualRail(), t.getStockpiledGoods(), transportedGoods);
        }
    }
}
