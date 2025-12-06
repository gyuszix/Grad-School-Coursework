package album;

/**
 * Represents a transformation that moves a shape to a new position.
 * This transformation updates the x and y coordinates of the shape's position.
 *
 * @param <T> the type of shape this transformation can be applied to, must extend {@code IShape}
 */
public class MoveTransform<T extends IShape> extends AbstractTransform<T> {

  /**
   * The new x-coordinate of the shape's position.
   */
  private final double newX;

  /**
   * The new y-coordinate of the shape's position.
   */
  private final double newY;

  /**
   * Constructs a {@code MoveTransform} with the specified new coordinates.
   *
   * @param newX the new x-coordinate for the shape's position
   * @param newY the new y-coordinate for the shape's position
   */
  public MoveTransform(double newX, double newY) {
    this.newX = newX;
    this.newY = newY;
    this.description = "Move to: (%.1f, %.1f)".formatted(newX, newY);
  }

  /**
   * Applies this move transformation to the specified shape.
   * The shape's position is updated to the new x and y coordinates.
   *
   * @param shape the shape to transform, must implement {@code IShape}
   */
  @Override
  public void apply(T shape) {
    shape.setPosition(newX, newY);
  }
}
