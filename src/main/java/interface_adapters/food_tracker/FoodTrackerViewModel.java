
package interface_adapters.food_tracker;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

/**
 * ViewModel for the Food Tracker use case.
 */
public class FoodTrackerViewModel {

    private FoodTrackerState state = new FoodTrackerState();

    private final PropertyChangeSupport support =
            new PropertyChangeSupport(this);

    public FoodTrackerState getState() {
        return state;
    }

    public void setState(FoodTrackerState state) {
        this.state = state;
    }

    public void firePropertyChanged() {
        support.firePropertyChange("state", null, this.state);
    }

    public void addPropertyChangeListener(
            PropertyChangeListener listener) {
        support.addPropertyChangeListener(listener);
    }
}