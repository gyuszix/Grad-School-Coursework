package album;

import org.testng.annotations.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for RectangleShape and OvalShape.
 */
public class ShapeTest {

  @Test
  public void testRectangleShapeValidInputs() {
    RectangleShape rectangle = new RectangleShape(
        "MyRectangle", 200, 200, 50, 100, 0.5, 0.5, 0.5);

    assertEquals("MyRectangle", rectangle.getName());
    assertEquals("rectangle", rectangle.getType());
    assertArrayEquals(new double[]{200, 200}, rectangle.getPosition());
    assertArrayEquals(new double[]{50, 100}, rectangle.getDimensions());
    assertArrayEquals(new double[]{0.5, 0.5, 0.5}, rectangle.getColor());
    assertEquals(
        "Type: rectangle, Name: MyRectangle, Position: (200.0, 200.0), Width: 50.0, Height: 100.0, Color: (0.5, 0.5, 0.5)",
        rectangle.getDescription()
    );
  }

  @Test
  public void testOvalShapeValidInputs() {
    OvalShape oval = new OvalShape(
        "MyOval", 300, 150, 60, 30, 0.1, 0.2, 0.3);

    assertEquals("MyOval", oval.getName());
    assertEquals("oval", oval.getType());
    assertArrayEquals(new double[]{300, 150}, oval.getPosition());
    assertArrayEquals(new double[]{60, 30}, oval.getDimensions());
    assertArrayEquals(new double[]{0.1, 0.2, 0.3}, oval.getColor());
    assertEquals(
        "Type: oval, Name: MyOval, Center: (300.0, 150.0), X radius: 60.0, Y radius: 30.0, Color: (0.1, 0.2, 0.3)",
        oval.getDescription()
    );
  }

  @Test
  public void testRectangleInvalidDimensions() {
    assertThrows(IllegalArgumentException.class, () ->
        new RectangleShape("InvalidRectangle", 100, 100, -50, 100, 0.5, 0.5, 0.5));
    assertThrows(IllegalArgumentException.class, () ->
        new RectangleShape("InvalidRectangle", 100, 100, 50, -100, 0.5, 0.5, 0.5));
  }

  @Test
  public void testOvalInvalidDimensions() {
    assertThrows(IllegalArgumentException.class, () ->
        new OvalShape("InvalidOval", 300, 150, -60, 30, 0.1, 0.2, 0.3));
    assertThrows(IllegalArgumentException.class, () ->
        new OvalShape("InvalidOval", 300, 150, 60, -30, 0.1, 0.2, 0.3));
  }

  @Test
  public void testRectangleInvalidColor() {
    assertThrows(IllegalArgumentException.class, () ->
        new RectangleShape("InvalidRectangle", 100, 100, 50, 100, -0.1, 0.5, 0.5));
    assertThrows(IllegalArgumentException.class, () ->
        new RectangleShape("InvalidRectangle", 100, 100, 50, 100, 0.5, 1.5, 0.5));
  }

  @Test
  public void testOvalInvalidColor() {
    assertThrows(IllegalArgumentException.class, () ->
        new OvalShape("InvalidOval", 300, 150, 60, 30, 1.1, 0.2, 0.3));
    assertThrows(IllegalArgumentException.class, () ->
        new OvalShape("InvalidOval", 300, 150, 60, 30, 0.1, -0.2, 0.3));
  }

  @Test
  public void testRectangleSetPosition() {
    RectangleShape rectangle = new RectangleShape(
        "MyRectangle", 200, 200, 50, 100, 0.5, 0.5, 0.5);
    rectangle.setPosition(300, 400);

    assertArrayEquals(new double[]{300, 400}, rectangle.getPosition());
  }

  @Test
  public void testOvalSetPosition() {
    OvalShape oval = new OvalShape(
        "MyOval", 300, 150, 60, 30, 0.1, 0.2, 0.3);
    oval.setPosition(400, 250);

    assertArrayEquals(new double[]{400, 250}, oval.getPosition());
  }

  @Test
  public void testRectangleSetDimensions() {
    RectangleShape rectangle = new RectangleShape(
        "MyRectangle", 200, 200, 50, 100, 0.5, 0.5, 0.5);
    rectangle.setDimensions(75, 125);

    assertArrayEquals(new double[]{75, 125}, rectangle.getDimensions());
  }

  @Test
  public void testOvalSetDimensions() {
    OvalShape oval = new OvalShape(
        "MyOval", 300, 150, 60, 30, 0.1, 0.2, 0.3);
    oval.setDimensions(80, 40);

    assertArrayEquals(new double[]{80, 40}, oval.getDimensions());
  }

  @Test
  public void testRectangleCopy() {
    RectangleShape rectangle = new RectangleShape(
        "MyRectangle", 200, 200, 50, 100, 0.5, 0.5, 0.5);
    IShape copy = rectangle.copy();

    assertNotSame(rectangle, copy);
    assertEquals(rectangle.getName(), copy.getName());
    assertArrayEquals(rectangle.getPosition(), copy.getPosition());
    assertArrayEquals(rectangle.getDimensions(), copy.getDimensions());
    assertArrayEquals(rectangle.getColor(), copy.getColor());
  }

  @Test
  public void testOvalCopy() {
    OvalShape oval = new OvalShape(
        "MyOval", 300, 150, 60, 30, 0.1, 0.2, 0.3);
    IShape copy = oval.copy();

    assertNotSame(oval, copy);
    assertEquals(oval.getName(), copy.getName());
    assertArrayEquals(oval.getPosition(), copy.getPosition());
    assertArrayEquals(oval.getDimensions(), copy.getDimensions());
    assertArrayEquals(oval.getColor(), copy.getColor());
  }
}
