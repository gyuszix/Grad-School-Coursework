package album;

import java.util.List;

/**
 * Represents a snapshot of the current state of the photo album.
 * A snapshot captures a moment in time by storing metadata
 * and the list of shapes in their current states.
 *
 * @param <T> the type of shapes stored in the snapshot, must extend {@code IShape}
 */
public interface ISnapshot<T extends IShape> {

  /**
   * Retrieves the unique identifier of this snapshot.
   *
   * @return the unique ID of the snapshot
   */
  String getID();

  /**
   * Retrieves the timestamp when this snapshot was taken.
   *
   * @return the timestamp of the snapshot
   */
  String getTimeStamp();

  /**
   * Retrieves the description associated with this snapshot.
   * This description provides context or details about the snapshot.
   *
   * @return the description of the snapshot
   */
  String getDescription();

  /**
   * Retrieves an unmodifiable list of shapes captured in this snapshot.
   * Each shape reflects its state at the time the snapshot was taken.
   *
   * @return the list of shapes in their captured state
   */
  List<T> getShapes();

  /**
   * Returns a string representation of the snapshot, including its metadata
   * (ID, timestamp, and description) and the details of all captured shapes.
   *
   * @return a string representation of the snapshot
   */
  String toString();
}
