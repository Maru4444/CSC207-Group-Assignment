package interface_adapters.nutritional_goals_monitor;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

public class NutritionalGoalsMonitorViewModel {
  private NutritionalGoalsMonitorState state = new NutritionalGoalsMonitorState();
  private final PropertyChangeSupport support = new PropertyChangeSupport(this);

  public NutritionalGoalsMonitorState getState() { return state; }
  public void setState(NutritionalGoalsMonitorState state) { this.state = state; }

  public void firePropertyChanged() {
    support.firePropertyChange("state", null, this.state);
  }

  public void addPropertyChangeListener(PropertyChangeListener listener) {
    support.addPropertyChangeListener(listener);
  }
}
