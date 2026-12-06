
package app;

import javax.swing.*;

/**
 * The Main class of the application.
 */
public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            AppBuilder appBuilder = new AppBuilder();

            JFrame application = appBuilder
                    .addFoodTrackerView()
                    .addNutritionalGoalsView()
                    .addRecipeCreatorView()
                    .addFoodTrackerUseCase()
                    .addNutritionalGoalsUseCase()
                    .addRecipeCreatorUseCase()
                    .build();

            application.pack();
            application.setSize(1000, 750);
            application.setLocationRelativeTo(null);
            application.setVisible(true);
        });
    }
}