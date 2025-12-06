package album;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class PhotoAlbumModelTest {

  @Test
  public void testAddShape() {
    IAlbumModel model = new PhotoAlbumModel();
    IShape rect = new RectangleShape("rect1", 50, 50, 100, 200, 0.5, 0.5, 0.5);

    model.addShape(rect);
    assertEquals(rect, model.getShape("rect1"));
  }

  @Test
  public void testRemoveShape() {
    IAlbumModel model = new PhotoAlbumModel();
    IShape rect = new RectangleShape("rect1", 50, 50, 100, 200, 0.5, 0.5, 0.5);
    model.addShape(rect);

    model.removeShape("rect1");
    assertNull(model.getShape("rect1"));
  }

  @Test
  public void testTakeSnapshot() {
    IAlbumModel model = new PhotoAlbumModel();
    IShape rect = new RectangleShape("rect1", 50, 50, 100, 200, 0.5, 0.5, 0.5);
    model.addShape(rect);

    model.takeSnapshot("Initial setup");
    List<ISnapshot> snapshots = model.getAllSnapshots();
    assertEquals(1, snapshots.size());
    assertEquals("Initial setup", snapshots.get(0).getDescription());
  }
}
