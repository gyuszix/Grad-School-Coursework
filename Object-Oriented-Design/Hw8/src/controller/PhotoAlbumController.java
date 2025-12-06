package controller;

import album.IAlbumModel;
import view.IView;

/**
 * Controller for the Photo Album application.
 * This class coordinates interactions between the model and the view.
 */
public class PhotoAlbumController {

  private final IAlbumModel model;
  private final IView view;

  /**
   * Constructs a PhotoAlbumController with the given model and view.
   *
   * @param model the photo album model
   * @param view  the view for displaying the album
   */
  public PhotoAlbumController(IAlbumModel model, IView view) {
    if (model == null || view == null) {
      throw new IllegalArgumentException("Model and View cannot be null.");
    }
    this.model = model;
    this.view = view;
  }

  /**
   * Runs the application by setting the snapshots in the view
   * and starting the view's display.
   */
  public void run() {
    try {
      System.out.println("Controller: Retrieving snapshots...");
      var snapshots = model.getAllSnapshots();

      if (snapshots.isEmpty()) {
        throw new IllegalStateException("No snapshots available to display. Check input processing.");
      }

      System.out.println("Controller: Setting snapshots to the view...");
      view.setSnapshots(snapshots);

      System.out.println("Controller: Displaying view...");
      view.display();
    } catch (IllegalStateException e) {
      System.err.println("Application error: " + e.getMessage());
      e.printStackTrace(); // Optional: helpful for debugging
    } catch (Exception e) {
      System.err.println("An unexpected error occurred while running the controller: " + e.getMessage());
      e.printStackTrace(); // Optional: helpful for debugging
    }
  }
}
