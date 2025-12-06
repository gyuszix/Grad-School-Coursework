package album;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for transformations: MoveTransform, ChangeColorTransform, and ResizeTransform.
 */
public class TransformTest {

  @Test
  public void testMoveTransformValidInputs() {
    IShape rectangle = new RectangleShape("R", 200, 200, 50, 100, 0.5, 0.5, 0.5);
    MoveTransform<IShape> moveTransform = new MoveTransform<>(300, 400);

    moveTransform.apply(rectangle);

    assertArrayEquals(new double[]{300, 400}, rectangle.getPosition());
    assertEquals("Move to: (300.0, 400.0)", moveTransform.getDescription());
  }

  @Test
  public void testMoveTransformNoChange() {
    IShape oval = new OvalShape("O", 100, 100, 30, 20, 0.3, 0.4, 0.5);
    MoveTransform<IShape> moveTransform = new MoveTransform<>(100, 100);

    moveTransform.apply(oval);

    assertArrayEquals(new double[]{100, 100}, oval.getPosition());
  }

  @Test
  public void testChangeColorTransformValidInputs() {
    IShape rectangle = new RectangleShape("R", 200, 200, 50, 100, 0.5, 0.5, 0.5);
    ChangeColorTransform<IShape> changeColor = new ChangeColorTransform<>(rectangle, 0.1, 0.2, 0.3);

    changeColor.apply(rectangle);

    assertArrayEquals(new double[]{0.1, 0.2, 0.3}, rectangle.getColor());
    assertEquals("Change color to: (0.10, 0.20, 0.30)", changeColor.getDescription());
  }

  @Test
  public void testChangeColorTransformInvalidColor() {
    IShape oval = new OvalShape("O", 100, 100, 30, 20, 0.3, 0.4, 0.5);

    assertThrows(IllegalArgumentException.class, () ->
        new ChangeColorTransform<>(oval, -0.1, 0.2, 0.3));
    assertThrows(IllegalArgumentException.class, () ->
        new ChangeColorTransform<>(oval, 0.1, 1.2, 0.3));
  }

  @Test
  public void testResizeTransformValidInputsRectangle() {
    IShape rectangle = new RectangleShape("R", 200, 200, 50, 100, 0.5, 0.5, 0.5);
    ResizeTransform<IShape> resizeTransform = new ResizeTransform<>(25, 75);

    resizeTransform.apply(rectangle);

    assertArrayEquals(new double[]{25, 75}, rectangle.getDimensions());
    assertEquals("Resize to: Dim1 = 25.0 Dim2 = 75.0", resizeTransform.getDescription());
  }

  @Test
  public void testResizeTransformValidInputsOval() {
    IShape oval = new OvalShape("O", 100, 100, 30, 20, 0.3, 0.4, 0.5);
    ResizeTransform<IShape> resizeTransform = new ResizeTransform<>(50, 60);

    resizeTransform.apply(oval);

    assertArrayEquals(new double[]{50, 60}, oval.getDimensions());
    assertEquals("Resize to: Dim1 = 50.0 Dim2 = 60.0", resizeTransform.getDescription());
  }

  @Test
  public void testResizeTransformInvalidDimensions() {
    assertThrows(IllegalArgumentException.class, () ->
        new ResizeTransform<>(-10, 50));
    assertThrows(IllegalArgumentException.class, () ->
        new ResizeTransform<>(0, 50));
  }

  @Test
  public void testResizeTransformApplyTooManyDimensions() {
    IShape rectangle = new RectangleShape("R", 200, 200, 50, 100, 0.5, 0.5, 0.5);
    ResizeTransform<IShape> resizeTransform = new ResizeTransform<>(25, 75, 100);

    assertThrows(IllegalArgumentException.class, () ->
        resizeTransform.apply(rectangle));
  }

  @Test
  public void testMoveTransformEdgeCases() {
    IShape rectangle = new RectangleShape("R", 0, 0, 50, 100, 0.5, 0.5, 0.5);
    MoveTransform<IShape> moveTransform = new MoveTransform<>(Double.MAX_VALUE, Double.MIN_VALUE);

    moveTransform.apply(rectangle);

    assertArrayEquals(new double[]{Double.MAX_VALUE, Double.MIN_VALUE}, rectangle.getPosition());
  }

  @Test
  public void testTransformChaining() {
    IShape oval = new OvalShape("O", 0, 0, 30, 20, 0.3, 0.4, 0.5);

    MoveTransform<IShape> move = new MoveTransform<>(200, 200);
    ResizeTransform<IShape> resize = new ResizeTransform<>(60, 40);
    ChangeColorTransform<IShape> color = new ChangeColorTransform<>(oval, 0.9, 0.8, 0.7);

    move.apply(oval);
    assertArrayEquals(new double[]{200, 200}, oval.getPosition());

    resize.apply(oval);
    assertArrayEquals(new double[]{60, 40}, oval.getDimensions());

    color.apply(oval);
    assertArrayEquals(new double[]{0.9, 0.8, 0.7}, oval.getColor());
  }
}
