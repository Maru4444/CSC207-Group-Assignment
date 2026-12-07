package interface_adapters.food_tracker;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

/** ViewModel for the Food Tracker use case. */
public class FoodTrackerViewModel {

  private FoodTrackerState state = new FoodTrackerState();

  private final PropertyChangeSupport support = new PropertyChangeSupport(this);

  public FoodTrackerState getState() {
    return state;
  }

  public void setState(FoodTrackerState state) {
    this.state = state;
  }

  /** Notifies the view when the state changes. */
  public void firePropertyChanged() {
    support.firePropertyChange("state", null, this.state);
  }

  /** Listens for when the state changes. */
  public void addPropertyChangeListener(PropertyChangeListener listener) {
    support.addPropertyChangeListener(listener);
  }
}
