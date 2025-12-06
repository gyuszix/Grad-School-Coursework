package album;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the PhotoAlbumModel class.
 */
public class PhotoAlbumModelTest {

  private PhotoAlbumModel model;
  private IShape rectangle;
  private IShape oval;

  @BeforeEach
  public void setUp() {
    model = new PhotoAlbumModel();
    rectangle = new RectangleShape("R", 200, 200, 50, 100, 1.0, 0.0, 0.0);
    oval = new OvalShape("O", 500, 100, 60, 30, 0.0, 0.0, 1.0);
  }


  @Test
  public void testAddDuplicateShape() {
    model.addShape(rectangle);
    assertThrows(IllegalArgumentException.class, () -> model.addShape(rectangle));
  }

  @Test
  public void testAddNullShape() {
    assertThrows(IllegalArgumentException.class, () -> model.addShape(null));
  }


  @Test
  public void testRemoveNonExistentShape() {
    model.addShape(rectangle);
    assertThrows(IllegalArgumentException.class, () -> model.removeShape("NonExistentShape"));
  }

  @Test
  public void testRemoveShapeFromEmptyModel() {
    assertThrows(IllegalArgumentException.class, () -> model.removeShape("R"));
  }


  @Test
  public void testApplyTransformToNonExistentShape() {
    MoveTransform<IShape> moveTransform = new MoveTransform<>(300, 400);
    assertThrows(IllegalArgumentException.class, () -> model.applyTransform("NonExistentShape", moveTransform));
  }

  @Test
  public void testTakeSnapshot() {
    model.addShape(rectangle);
    model.addShape(oval);

    model.takeSnapshot("Initial snapshot");

    List<ISnapshot<IShape>> snapshots = model.getAllSnapshots();
    assertEquals(1, snapshots.size());
    ISnapshot<IShape> snapshot = snapshots.get(0);

    assertEquals("Initial snapshot", snapshot.getDescription());
    assertEquals(2, snapshot.getShapes().size());
  }


  @Test
  public void testGetSnapshotByID() {
    model.addShape(rectangle);
    model.takeSnapshot("Test Snapshot");
    ISnapshot<IShape> snapshot = model.getAllSnapshots().get(0);

    ISnapshot<IShape> retrievedSnapshot = model.getSnapshot(snapshot.getID());
    assertEquals(snapshot, retrievedSnapshot);
  }

  @Test
  public void testGetSnapshotByInvalidID() {
    assertThrows(IllegalArgumentException.class, () -> model.getSnapshot("InvalidID"));
  }

  @Test
  public void testGetAllSnapshotsEmpty() {
    List<ISnapshot<IShape>> snapshots = model.getAllSnapshots();
    assertTrue(snapshots.isEmpty());
  }

  @Test
  public void testToString() {
    model.addShape(rectangle);
    model.addShape(oval);
    model.takeSnapshot("Snapshot Test");

    String result = model.toString();
    assertTrue(result.contains("Photo Album Model:"));
    assertTrue(result.contains("Shapes:"));
    assertTrue(result.contains(rectangle.getDescription()));
    assertTrue(result.contains(oval.getDescription()));
    assertTrue(result.contains("Snapshots:"));
  }
}
