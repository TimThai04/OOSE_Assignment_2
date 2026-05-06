package edu.curtin.oose2024s2.assignment2.control;

import java.util.logging.Logger;

import edu.curtin.oose2024s2.assignment2.TownsInput;
import edu.curtin.oose2024s2.assignment2.model.*;
import edu.curtin.oose2024s2.assignment2.view.*;

import java.io.IOException;

public class CivilisationController {
    private static final Logger LOGGER = Logger.getLogger(CivilisationController.class.getName());

    private TownsInput inp;
    private ConsoleOutput view;
    private MessageSubject messageSubject = new MessageSubject();
    private DaySubject daySubject = new DaySubject();
    private Civilisation civilisation;

    public CivilisationController(TownsInput pInput, Civilisation pCivilisation, ConsoleOutput pView,
            FileLogger pWriter, CivilisationObserver pCObserver)
            throws IOException {
        this.inp = pInput;
        this.civilisation = pCivilisation;
        this.view = pView;

        messageSubject.addObserver(view);
        messageSubject.addObserver(pWriter);

        daySubject.addObserver(pCObserver);
    }

    public void startSim() {
        LOGGER.info("Starting simulation");

        try {
            // Skip day 0
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new AssertionError(e);
            }
            civilisation.nextDay();
            while (System.in.available() == 0) {
                // ... ?

                // For illustration purposes -- this just prints out the messages as they come
                // in.
                System.out.println("---");
                view.displayMessage("Day " + civilisation.getDays() + ": ");
                String msg = inp.nextMessage();

                while (msg != null) {
                    civilisation.updateCivilisation(msg);
                    view.displayMessage(msg);
                    msg = inp.nextMessage();
                }
                System.out.println();

                messageSubject.notifyObservers(civilisation);
                daySubject.notifyObservers(civilisation);
                // Wait 1 second
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new AssertionError(e);
                }
            }
        } catch (IOException e) {
            LOGGER.severe("Simulation Failed");
            System.out.println("Error reading user input");
        }
    }
}
