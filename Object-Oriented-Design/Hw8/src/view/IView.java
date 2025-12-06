package view;


import album.ISnapshot;
import java.util.List;

/**
 * Represents the common attributes and behaviors of a view in the photo album.
 */
public interface IView {
  /**
   * Displays the View of the photo album
   * Should work with both html and graphical view
   */
  void display();

  /**
   * Sets the snapshots to be displayed in the view.
   * @param snapshots a list of snapshots to be displayed
   */
  void setSnapshots(List<ISnapshot> snapshots);


}
