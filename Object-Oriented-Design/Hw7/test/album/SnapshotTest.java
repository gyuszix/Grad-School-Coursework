package album;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Snapshot class.
 */
public class SnapshotTest {

  private List<IShape> shapes;
  private IShape rectangle;
  private IShape oval;
  private Snapshot<IShape> snapshot;

  @BeforeEach
  public void setUp() {
    rectangle = new RectangleShape("R", 200, 200, 50, 100, 1.0, 0.0, 0.0);
    oval = new OvalShape("O", 500, 100, 60, 30, 0.0, 0.0, 1.0);
    shapes = new ArrayList<>();
    shapes.add(rectangle);
    shapes.add(oval);
    snapshot = new Snapshot<>("Test Snapshot", shapes);
  }

  @Test
  public void testConstructor() {
    assertNotNull(snapshot);
    assertEquals("Test Snapshot", snapshot.getDescription());
    assertNotNull(snapshot.getID());
    assertNotNull(snapshot.getTimeStamp());
    assertEquals(2, snapshot.getShapes().size());
  }

  @Test
  public void testGetShapesImmutability() {
    List<IShape> snapshotShapes = snapshot.getShapes();
    assertThrows(UnsupportedOperationException.class, () -> snapshotShapes.add(new RectangleShape(
        "R2", 100, 100, 20, 40, 0.5, 0.5, 0.5)));
  }

  @Test
  public void testSnapshotDescriptionCanBeEmpty() {
    Snapshot<IShape> emptyDescriptionSnapshot = new Snapshot<>("", shapes);
    assertEquals("", emptyDescriptionSnapshot.getDescription());
  }

  @Test
  public void testSnapshotDescriptionCanBeNull() {
    Snapshot<IShape> nullDescriptionSnapshot = new Snapshot<>(null, shapes);
    assertNull(nullDescriptionSnapshot.getDescription());
  }

  @Test
  public void testSnapshotEmptyShapeList() {
    Snapshot<IShape> emptyShapesSnapshot = new Snapshot<>("Empty Shapes", new ArrayList<>());
    assertNotNull(emptyShapesSnapshot.getShapes());
    assertTrue(emptyShapesSnapshot.getShapes().isEmpty());
  }

  @Test
  public void testToString() {
    String result = snapshot.toString();

    assertTrue(result.contains("Snapshot ID:"));
    assertTrue(result.contains("Timestamp:"));
    assertTrue(result.contains("Description: Test Snapshot"));
    assertTrue(result.contains(rectangle.getDescription()));
    assertTrue(result.contains(oval.getDescription()));
  }

  @Test
  public void testToStringWithEmptyShapes() {
    Snapshot<IShape> emptyShapesSnapshot = new Snapshot<>("Empty Shapes", new ArrayList<>());
    String result = emptyShapesSnapshot.toString();

    assertTrue(result.contains("Snapshot ID:"));
    assertTrue(result.contains("Timestamp:"));
    assertTrue(result.contains("Description: Empty Shapes"));
    assertTrue(result.contains("Shape Information:"));
    assertFalse(result.contains("Name:"));
  }

  @Test
  public void testToStringWithNullDescription() {
    Snapshot<IShape> nullDescriptionSnapshot = new Snapshot<>(null, shapes);
    String result = nullDescriptionSnapshot.toString();

    assertTrue(result.contains("Snapshot ID:"));
    assertTrue(result.contains("Timestamp:"));
    assertTrue(result.contains("Description: null"));
    assertTrue(result.contains(rectangle.getDescription()));
    assertTrue(result.contains(oval.getDescription()));
  }

  @Test
  public void testGetIDIsUnique() {
    Snapshot<IShape> anotherSnapshot = new Snapshot<>("Another Snapshot", shapes);
    assertNotEquals(snapshot.getID(), anotherSnapshot.getID());
  }

  @Test
  public void testSnapshotWithNullShapesList() {
    assertThrows(NullPointerException.class, () -> new Snapshot<>("Null Shapes List", null));
  }
}
