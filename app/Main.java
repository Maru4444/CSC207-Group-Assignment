package app;

import javax.swing.*;

/**
 * The Main class of the application.
 */
public class Main {
    /**
     * Builds and runs the CA architecture of the application.
     *
     * @param args unused arguments
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            final AppBuilder appBuilder = new AppBuilder();
            final JFrame application = appBuilder
                    .addNutritionalGoalsView()
                    .addRecipeCreatorView()
                    .addNutritionalGoalsUseCase()
                    .addRecipeCreatorUseCase()
                    .build();

            application.pack();
            application.setLocationRelativeTo(null);
            application.setVisible(true);
        });
    }
  /**
   * Builds and runs the CA architecture of the application.
   *
   * @param args unused arguments
   */
  public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> {
      final AppBuilder appBuilder = new AppBuilder();
      final JFrame application = appBuilder
          .addNutritionalGoalsView()
          .addRecipeCreatorView()
          .addNutritionalGoalsUseCase()
          .addRecipeCreatorUseCase()
          .build();

      application.pack();
      application.setLocationRelativeTo(null);
      application.setVisible(true);
    });
  }
}
