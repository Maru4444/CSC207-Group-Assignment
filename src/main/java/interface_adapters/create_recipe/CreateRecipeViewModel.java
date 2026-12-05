package interface_adapters.create_recipe;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

/**
 * ViewModel for the Create Recipe use case.
 * Notifies the view when the state changes.
 */
public class CreateRecipeViewModel {

    private CreateRecipeState state;
    private final PropertyChangeSupport support;

    public CreateRecipeViewModel() {
        this.state = new CreateRecipeState();
        this.support = new PropertyChangeSupport(this);
    }

    public CreateRecipeState getState() {
        return state;
    }
    public void setState(CreateRecipeState newState) {
        this.state = newState;
    }

    public void firePropertyChanged() {
        // Notify the view that the state has changed.
        support.firePropertyChange("state", null, this.state);
    }

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        support.addPropertyChangeListener(listener);
    }
}
