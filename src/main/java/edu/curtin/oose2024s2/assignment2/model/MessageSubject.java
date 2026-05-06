package edu.curtin.oose2024s2.assignment2.model;

import java.util.*;

public class MessageSubject {
    private List<MessageObserver> observers = new ArrayList<>();

    public void addObserver(MessageObserver ob) {
        observers.add(ob);
    }

    public void removeObserver(MessageObserver ob) {
        observers.remove(ob);
    }

    public void notifyObservers(Civilisation civilisation) {
        for (MessageObserver o : observers) {
            o.update(civilisation);
        }
    }
}
