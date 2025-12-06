package album;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a snapshot of the current state of the photo album.
 * A snapshot captures the metadata (ID, timestamp, description) and the list of shapes
 * as they were at a specific moment in time.
 *
 * @param <T> the type of shapes stored in the snapshot, must extend {@code IShape}
 */
public class Snapshot<T extends IShape> extends AbstractSnapshot<T> {

  /**
   * The list of shapes captured in this snapshot.
   */
  private final List<T> shapes;

  /**
   * Constructs a {@code Snapshot} with the specified description and list of shapes.
   * The list of shapes is copied to ensure immutability and prevent external modification.
   *
   * @param description a brief description of the snapshot
   * @param shapes      the list of shapes captured in the snapshot
   */
  public Snapshot(String description, List<T> shapes) {
    super(description);
    this.shapes = new ArrayList<>(shapes);
  }

  /**
   * Retrieves the list of shapes captured in this snapshot.
   * The returned list is unmodifiable to ensure the integrity of the snapshot.
   *
   * @return an unmodifiable list of shapes in their captured state
   */
  @Override
  public List<T> getShapes() {
    return Collections.unmodifiableList(shapes);
  }

  /**
   * Returns a string representation of the snapshot.
   * The representation includes the snapshot's metadata (ID, timestamp, and description)
   * followed by detailed information about each shape captured in the snapshot.
   *
   * @return a formatted string representation of the snapshot
   */
  @Override
  public String toString() {
    StringBuilder snapshotDetails = new StringBuilder(super.toString());
    snapshotDetails.append("\nShape Information:\n");
    for (T shape : shapes) {
      snapshotDetails.append(shape.getDescription()).append("\n");
    }
    return snapshotDetails.toString().trim();
  }
}
