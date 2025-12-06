package album;

import java.util.List;

/**
 * Interface representing the model of a shapes photo album.
 * This model allows managing shapes, applying transformations,
 * capturing snapshots, and retrieving snapshot data.
 */
public interface IAlbumModel {

  /**
   * Adds a shape to the photo album.
   * @param shape the shape to be added to the album
   * @throws IllegalArgumentException if the shape is null or a shape with the same name already exists
   */
  void addShape(IShape shape);

  /**
   * Removes a shape from the photo album by its name.
   * @param shapeName the name of the shape to be removed
   * @throws IllegalArgumentException if no shape with the given name exists
   */
  void removeShape(String shapeName);

  /**
   * Applies a transformation to a specific shape in the photo album.
   * @param shapeName the name of the shape to be transformed
   * @param transform the transformation to apply
   * @throws IllegalArgumentException if the shape does not exist in the album
   */
  void applyTransform(String shapeName, ITransform transform);

  /**
   * Captures a snapshot of the current state of the photo album.
   * @param description a brief description of the snapshot
   */
  void takeSnapshot(String description);

  /**
   * Retrieves a list of all snapshots taken in the photo album.
   * @return an unmodifiable list of snapshots
   */
  List<ISnapshot> getAllSnapshots();

  /**
   * Retrieves a specific snapshot by its unique ID.
   * @param snapshotID the ID of the snapshot to retrieve
   * @return the snapshot with the specified ID
   * @throws IllegalArgumentException if no snapshot with the given ID exists
   */
  ISnapshot getSnapshot(String snapshotID);

  IShape getShape(String shapeName);
}
