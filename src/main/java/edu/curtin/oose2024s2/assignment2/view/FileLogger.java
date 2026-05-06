package edu.curtin.oose2024s2.assignment2.view;

import edu.curtin.oose2024s2.assignment2.model.*;
import edu.curtin.oose2024s2.assignment2.model.state.*;

import java.io.FileWriter;
import java.io.IOException;
import java.util.*;
import java.util.logging.Logger;

public class FileLogger implements MessageObserver {
    private static final Logger LOGGER = Logger.getLogger(FileLogger.class.getName());
    private String filename;

    public FileLogger(String pFilename) {
        this.filename = pFilename;
    }

    @Override
    public void update(Civilisation civilisation) {
        writeFile(civilisation);
    }

    public void writeFile(Civilisation civilisation) {
        try (var writer = new FileWriter(filename)) {
            Map<String, Town> towns = civilisation.getTowns();
            Map<String, Railway> railways = civilisation.getRailways();

            writer.write("graph Towns {\n");
            // Write town names
            for (Map.Entry<String, Town> town : towns.entrySet()) {
                writer.write(town.getKey() + "\n");
            }

            // Write Railway connections
            for (Map.Entry<String, Railway> rail : railways.entrySet()) {
                String[] townList = rail.getKey().split(" ");
                writer.write("  " + townList[0] + " -- " + townList[1]);

                RailwayState state = rail.getValue().getState();
                if (state instanceof SingleConstructionState) {
                    writer.write(" [style=\"dashed\"]\n");
                } else if (state instanceof SingleTrackState) {
                    writer.write("\n");
                } else if (state instanceof DualConstructionState) {
                    writer.write(" [style=\"dashed\",color=\"black:black\"]\n");
                } else {
                    writer.write(" [color=\"black:black\"]\n");
                }
            }
            writer.write("}");
        } catch (IOException e) {
            LOGGER.severe(() -> "Error in writing to file: " + filename);
            System.err.println("Error in writing to file");
        }
    }
}
