import data_access.InMemoryRecipeManagerDataAccessObject;

import interface_adapters.recipe_manager.RecipeManagerController;
import interface_adapters.recipe_manager.RecipeManagerPresenter;
import interface_adapters.recipe_manager.RecipeManagerViewModel;

import use_case.RecipeManager.RecipeManagerInteractor;

public class Main {

    public static void main(String[] args) {

        // Create the data access object
        InMemoryRecipeManagerDataAccessObject recipeDataAccess =
                new InMemoryRecipeManagerDataAccessObject();

        // Create the ViewModel
        RecipeManagerViewModel viewModel =
                new RecipeManagerViewModel();

        // Create the Presenter
        RecipeManagerPresenter presenter =
                new RecipeManagerPresenter(viewModel);

        // Create the Interactor
        RecipeManagerInteractor interactor =
                new RecipeManagerInteractor(recipeDataAccess, presenter);

        // Create the Controller
        RecipeManagerController controller =
                new RecipeManagerController(interactor);
    }
}