package interface_adapters.RecipeManager;

import interface_adapters.RecipeManager.RecipeManagerState;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

/** ViewModel for the Recipe Manager. Notifies the view when the state changes. */
public class RecipeManagerViewModel {

  private RecipeManagerState state;
  private final PropertyChangeSupport support;

  /** Construct the ViewModel for the Food Tracker use case. */
  public RecipeManagerViewModel() {
    this.state = new RecipeManagerState();
    this.support = new PropertyChangeSupport(this);
  }

  public RecipeManagerState getState() {
    return state;
  }

  public void setState(RecipeManagerState newState) {
    RecipeManagerState oldState = this.state;
    this.state = newState;

    support.firePropertyChange("state", oldState, newState);
  }

  /** Listens for when the state changes. */
  public void addPropertyChangeListener(PropertyChangeListener listener) {
    support.addPropertyChangeListener(listener);
  }
}
