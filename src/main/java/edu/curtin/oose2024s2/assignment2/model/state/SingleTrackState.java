package edu.curtin.oose2024s2.assignment2.model.state;

import edu.curtin.oose2024s2.assignment2.model.Railway;

public class SingleTrackState implements RailwayState {
    @Override
    public void constructionChange(Railway r) {
        r.setState(new DualConstructionState());
        r.setConstrDays(4);
    }
}
