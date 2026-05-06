package edu.curtin.oose2024s2.assignment2.model;

import edu.curtin.oose2024s2.assignment2.model.state.SingleTrackState;

import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;

public class Civilisation {
    private static final Logger LOGGER = Logger.getLogger(Civilisation.class.getName());

    private TownFactory tFactory = new TownFactory();
    private RailwayFactory rFactory = new RailwayFactory();

    private Map<String, Town> towns = new HashMap<>();
    private Map<String, Railway> rails = new HashMap<>();
    private int day;

    public Civilisation() {
        day = 0;
    }

    public void updateCivilisation(String msg) {
        String townName;
        String townNameA = "";
        String townNameB = "";
        Town townA;
        Town townB;
        int population;
        String railKey = "";

        String[] msgArg = msg.split(" ");
        if (msgArg.length == 3) {
            String action = msgArg[0];

            switch (action) {
                case "town-founding": // New town being founded
                    townName = msgArg[1];

                    if (towns.containsKey(townName)) {
                        LOGGER.warning(() -> "Parsed town exists");
                        return;
                    }

                    try {
                        population = Integer.parseInt(msgArg[2]);
                        if (population > 0) // Ensure the population is valid
                        {
                            Town newTown = tFactory.createTown(townName, population);
                            towns.put(townName, newTown);
                        } else {
                            LOGGER.warning("Town population is negative");
                        }
                    } catch (NumberFormatException e) {
                        LOGGER.warning("Town population was not parsed");
                    }

                    break;

                case "town-population": // Town population update
                    townName = msgArg[1];
                    if (towns.containsKey(townName)) {
                        try {
                            population = Integer.parseInt(msgArg[2]); // New population

                            if (population > 0) {
                                Town town = towns.get(townName);
                                town.setPopulation(population);
                            } else {
                                LOGGER.warning("Town population is negative");
                            }
                        } catch (NumberFormatException e) {
                            LOGGER.warning("Town population was not parsed");
                        }
                    } else {
                        LOGGER.warning("Parsed town does not exist");
                    }
                    break;

                case "railway-construction":
                    townNameA = msgArg[1];
                    townNameB = msgArg[2];
                    railKey = townNameA + " " + townNameB;
                    if (!rails.containsKey(railKey) && towns.containsKey(townNameA)
                            && towns.containsKey(townNameB)) {
                        townA = towns.get(townNameA);
                        townB = towns.get(townNameB);

                        Railway newRail = rFactory.createRailway(townA, townB);

                        townA.addRailway(msgArg[1] + " " + msgArg[2], newRail);
                        townB.addRailway(msgArg[1] + " " + msgArg[2], newRail);
                        rails.put(msgArg[1] + " " + msgArg[2], newRail);
                    } else {
                        LOGGER.warning("Railway could not be built.");
                    }
                    break;

                case "railway-duplication": // New railway being built
                    if (rails.containsKey(msgArg[1] + " " + msgArg[2])) {
                        railKey = msgArg[1] + " " + msgArg[2];
                        townNameA = msgArg[1];
                        townNameB = msgArg[2];
                    } else if (rails.containsKey(msgArg[2] + " " + msgArg[1])) {
                        railKey = msgArg[2] + " " + msgArg[1];
                        townNameA = msgArg[2];
                        townNameB = msgArg[1];
                    }

                    if (rails.get(railKey).getState() instanceof SingleTrackState) {
                        townA = towns.get(townNameA);
                        townB = towns.get(townNameB);

                        Railway rail = rails.get(railKey);
                        rail.getState().constructionChange(rail);

                        townA.addRailway(msgArg[1] + " " + msgArg[2], rail);
                        townB.addRailway(msgArg[1] + " " + msgArg[2], rail);
                        rails.put(msgArg[1] + " " + msgArg[2], rail);
                    } else {
                        LOGGER.warning("Railway could not be duplicated.");
                    }
                    break;

                default: // Unexpected action
                    LOGGER.warning(() -> "Unexpected action read");
                    break;
            }
        } else {
            LOGGER.warning(() -> "Message has too many arguments");
        }
    }

    // Getters
    public Map<String, Town> getTowns() {
        return towns;
    }

    public Map<String, Railway> getRailways() {
        return rails;
    }

    public int getDays() {
        return day;
    }

    // Setters
    public void nextDay() {
        day++;
    }
}
