package album;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

/**
 * Represents the common functionality of a snapshot in the photo album.
 * A snapshot captures the state of all shapes in the album at a particular
 * moment, along with metadata such as a unique ID, timestamp, and description.
 *
 * @param <T> the type of shapes stored in the snapshot, must extend {@code IShape}
 */
public abstract class AbstractSnapshot<T extends IShape> implements ISnapshot<T> {

  /**
   * The unique identifier of the snapshot.
   */
  protected String id;

  /**
   * The timestamp when the snapshot was created.
   */
  protected String timeStamp;

  /**
   * The optional description of the snapshot.
   */
  protected String description;

  /**
   * Constructs an abstract snapshot with the specified description.
   * The snapshot is automatically assigned a unique ID and a timestamp
   * indicating when it was created.
   *
   * @param description a brief description of the snapshot, may be null or empty
   */
  public AbstractSnapshot(String description) {
    this.id = UUID.randomUUID().toString();
    this.timeStamp = LocalDateTime.now().toString();
    this.description = description;
  }

  /**
   * Retrieves the unique identifier of the snapshot.
   *
   * @return the unique ID of the snapshot
   */
  @Override
  public String getID() {
    return this.id;
  }

  /**
   * Retrieves the timestamp when the snapshot was created.
   *
   * @return the timestamp of the snapshot
   */
  @Override
  public String getTimeStamp() {
    return this.timeStamp;
  }

  /**
   * Retrieves the description of the snapshot.
   * The description provides context or details about the snapshot.
   *
   * @return the description of the snapshot
   */
  @Override
  public String getDescription() {
    return this.description;
  }

  /**
   * Retrieves the list of shapes captured in the snapshot.
   * Subclasses must provide the implementation for storing and
   * returning shapes in the snapshot.
   *
   * @return a list of shapes captured in the snapshot
   */
  @Override
  public abstract List<T> getShapes();

  /**
   * Returns a string representation of the snapshot.
   * This includes the snapshot's unique ID, timestamp, and description.
   *
   * @return a formatted string representation of the snapshot
   */
  @Override
  public String toString() {
    return String.format(
        "Snapshot ID: %s\nTimestamp: %s\nDescription: %s",
        getID(), getTimeStamp(), getDescription());
  }
}
