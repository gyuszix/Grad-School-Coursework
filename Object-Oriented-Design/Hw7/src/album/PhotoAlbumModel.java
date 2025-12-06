package album;

import java.util.*;

/**
 * Represents a photo album model that contains shapes and snapshots.
 * It has the ability to add shapes, remove shapes, apply transformations to shapes, take snapshots,
 * get all snapshots, and get a specific snapshot.
 * It has A map for strings and shapes, and a list of snapshots.
 */
public class PhotoAlbumModel implements IAlbumModel {

  private final Map<String, IShape> shapes;
  private final List<ISnapshot<IShape>> snapshots;

  /**
   * Constructor for PhotoAlbumModel.
   * Initializes the shapes map and snapshots list.
   */
  public PhotoAlbumModel() {
    this.shapes = new HashMap<>();
    this.snapshots = new ArrayList<>();
  }

  /**
   * Adds a shape to the album.
   * @param shape is a subtype of IShape
   *              and cannot be null or a duplicate.
   *It can only be added if it doesn't already exist in the map.
   */
  @Override
  public void addShape(IShape shape) {
    if (shape == null || shapes.containsKey(shape.getName())) {
      throw new IllegalArgumentException("Shape cannot be null or duplicate.");
    }
    shapes.put(shape.getName(), shape);
  }

  /**
   * Removes a shape from the album.
   * @param shapeName is the name of the shape to be removed.
   *                  If it doesn't exist, an exception is thrown.
   */
  @Override
  public void removeShape(String shapeName) {
    if (!shapes.containsKey(shapeName)) {
      throw new IllegalArgumentException("Shape does not exist.");
    }
    shapes.remove(shapeName);
  }

  /**
   * Applies a transformation to a shape.
   * This is purposefully done through the ITransform interface.
   * For better scalability, and clear separation of concerns.
   * @param shapeName is the name of the shape to be transformed.
   * @param transform is the transformation to be applied.
   *                  The implementation comes from the ITransform interface.
   */
  @Override
  public void applyTransform(String shapeName, ITransform<IShape> transform) {
    IShape shape = shapes.get(shapeName);
    if (shape == null) {
      throw new IllegalArgumentException("Shape does not exist.");
    }
    transform.apply(shape);
  }

  /**
   * Takes a snapshot of the current state of the album.
   * @param description is the visual description of the snapshot.
   *It iterates through the shapes and makes a copy of each shape.
   *
   */
  @Override
  public void takeSnapshot(String description) {
    List<IShape> shapeCopies = new ArrayList<>();
    for (IShape shape : shapes.values()) {
      shapeCopies.add(shape.copy());
    }
    ISnapshot<IShape> snapshot = new Snapshot<>(description, shapeCopies);
    snapshots.add(snapshot);
  }

  /**
   *This method returns all the snapshots in the album.
   * There is a nested generic type here.
   * Making sure there is type safety for both the list and the elements.
   * @return a immutable list of snapshots.
   */
  @Override
  public List<ISnapshot<IShape>> getAllSnapshots() {
    return Collections.unmodifiableList(snapshots);
  }

  /**
   * Getter for Snapshot by ID
   * @param snapshotID random ID string for the snapshot
   * @return the snapshot with the given ID
   */
  @Override
  public ISnapshot<IShape> getSnapshot(String snapshotID) {
    for (ISnapshot<IShape> snapshot : snapshots) {
      if (snapshot.getID().equals(snapshotID)) {
        return snapshot;
      }
    }
    throw new IllegalArgumentException("Snapshot does not exist.");
  }

  /**
   * String representation of the photo album model.
   * I used SB easier implication of string concatenation.
   * @return string representation of the photo album model.
   * For the blind.
   */
  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder("Photo Album Model:\n");
    sb.append("Shapes:\n");
    for (IShape shape : shapes.values()) {
      sb.append(shape.getDescription()).append("\n");
    }
    sb.append("\nSnapshots:\n");
    for (ISnapshot<IShape> snapshot : snapshots) {
      sb.append(snapshot).append("\n");
    }
    return sb.toString().trim();
  }
}
