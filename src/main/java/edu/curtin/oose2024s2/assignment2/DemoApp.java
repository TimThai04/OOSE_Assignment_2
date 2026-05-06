package edu.curtin.oose2024s2.assignment2;

import java.io.*;

import edu.curtin.oose2024s2.assignment2.control.CivilisationController;
import edu.curtin.oose2024s2.assignment2.model.*;
import edu.curtin.oose2024s2.assignment2.view.*;

/**
 * Use this code to get started on Assignment 2. You are free to modify or
 * replace this file as
 * needed (to fulfil the assignment requirements, of course).
 */
public class DemoApp {

    public static void main(String[] args) throws IOException {
        TownsInput inp = new TownsInput();
        Civilisation civilisation = new Civilisation();
        ConsoleOutput view = new ConsoleOutput();
        FileLogger writer = new FileLogger("simoutput.dot");
        CivilisationObserver tObserver = new CivilisationObserver();
        // TownsInput inp = new TownsInput(123); // Seed for the random number generator
        // inp.setErrorProbability(0.0);

        CivilisationController civilisationController = new CivilisationController(inp, civilisation, view, writer, tObserver);

        civilisationController.startSim();
    }
}
