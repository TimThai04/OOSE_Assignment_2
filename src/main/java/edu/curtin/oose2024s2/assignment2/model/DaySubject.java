package edu.curtin.oose2024s2.assignment2.model;

import java.util.ArrayList;
import java.util.List;

public class DaySubject {
    private List<NewDayObserver> observers = new ArrayList<>();

    public void addObserver(NewDayObserver ob) {
        observers.add(ob);
    }

    public void removeObserver(NewDayObserver ob) {
        observers.remove(ob);
    }

    public void notifyObservers(Civilisation civilisation) {
        for (NewDayObserver ob : observers) {
            ob.update(civilisation);
        }
    }
}
