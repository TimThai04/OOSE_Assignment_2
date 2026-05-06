package edu.curtin.oose2024s2.assignment2.model.state;

import edu.curtin.oose2024s2.assignment2.model.Railway;

public class SingleConstructionState implements RailwayState {
    @Override
    public void constructionChange(Railway r) {
        if (r.getConstrDays() == 0) {
            r.setState(new SingleTrackState());
        } else {
            int days = r.getConstrDays() - 1;
            r.setConstrDays(days);
        }
    }
}
