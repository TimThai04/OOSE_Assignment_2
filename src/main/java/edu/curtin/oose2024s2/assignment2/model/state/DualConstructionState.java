package edu.curtin.oose2024s2.assignment2.model.state;

import edu.curtin.oose2024s2.assignment2.model.Railway;

public class DualConstructionState implements RailwayState {
    @Override
    public void constructionChange(Railway r) {
        if (r.getConstrDays() == 0) {
            r.setState(new DualTrackState());
        } else {
            int days = r.getConstrDays() - 1;
            r.setConstrDays(days);
        }
    }
}
