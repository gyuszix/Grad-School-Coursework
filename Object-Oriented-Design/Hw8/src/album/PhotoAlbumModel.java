package album;

import java.util.*;

/**
 * Represents the photo album model containing shapes and snapshots.
 */
public class PhotoAlbumModel implements IAlbumModel {

  private final Map<String, IShape> shapes; // Maps shape names to their instances
  private final List<ISnapshot> snapshots; // List of snapshots

  public PhotoAlbumModel() {
    this.shapes = new HashMap<>();
    this.snapshots = new ArrayList<>();
  }

  @Override
  public void addShape(IShape shape) {
    if (shape == null) {
      throw new IllegalArgumentException("Shape cannot be null.");
    }
    if (shapes.containsKey(shape.getName())) {
      throw new IllegalArgumentException("A shape with the name '" + shape.getName() + "' already exists.");
    }
    shapes.put(shape.getName(), shape);
    System.out.println("Added shape: " + shape.getName() + " of type " + shape.getType());
  }

  @Override
  public void removeShape(String shapeName) {
    if (!shapes.containsKey(shapeName)) {
      throw new IllegalArgumentException("Shape '" + shapeName + "' does not exist.");
    }
    shapes.remove(shapeName);
    System.out.println("Removed shape: " + shapeName);
  }

  @Override
  public void applyTransform(String shapeName, ITransform transform) {
    IShape shape = shapes.get(shapeName);
    if (shape == null) {
      throw new IllegalArgumentException("Shape '" + shapeName + "' does not exist.");
    }
    transform.apply(shape);
    System.out.println("Applied transform to shape: " + shapeName);
  }

  @Override
  public void takeSnapshot(String description) {
    List<IShape> shapeCopies = new ArrayList<>();
    for (IShape shape : shapes.values()) {
      shapeCopies.add(shape.copy());
    }
    snapshots.add(new Snapshot(description, shapeCopies));
    System.out.println("Snapshot taken: " + description);
  }

  @Override
  public List<ISnapshot> getAllSnapshots() {
    System.out.println("Retrieving all snapshots. Count: " + snapshots.size());
    return Collections.unmodifiableList(snapshots);
  }

  @Override
  public ISnapshot getSnapshot(String snapshotID) {
    for (ISnapshot snapshot : snapshots) {
      if (snapshot.getID().equals(snapshotID)) {
        return snapshot;
      }
    }
    throw new IllegalArgumentException("Snapshot with ID '" + snapshotID + "' does not exist.");
  }

  @Override
  public IShape getShape(String name) {
    return shapes.get(name);
  }
}
