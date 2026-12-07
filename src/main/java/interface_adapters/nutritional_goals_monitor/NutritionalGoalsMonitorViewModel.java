package interface_adapters.nutritional_goals_monitor;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

/** ViewModel for the Nutritional Goals Monitor use case. */
public class NutritionalGoalsMonitorViewModel {
  private NutritionalGoalsMonitorState state = new NutritionalGoalsMonitorState();
  private final PropertyChangeSupport support = new PropertyChangeSupport(this);

  public NutritionalGoalsMonitorState getState() {
    return state;
  }

  public void setState(NutritionalGoalsMonitorState state) {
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
