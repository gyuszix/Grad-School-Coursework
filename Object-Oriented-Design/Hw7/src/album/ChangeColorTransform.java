package album;

/**
 * Represents a transformation that changes the color of a shape.
 * This transformation updates the red, green, and blue components of a shape's color.
 *
 * @param <T> the type of shape this transformation can be applied to, must extend {@code IShape}
 */
public class ChangeColorTransform<T extends IShape> extends AbstractTransform<T> {

  /**
   * The new red component of the shape's color.
   */
  private final double newRed;

  /**
   * The new green component of the shape's color.
   */
  private final double newGreen;

  /**
   * The new blue component of the shape's color.
   */
  private final double newBlue;

  /**
   * Constructs a {@code ChangeColorTransform} with the specified new color components.
   * The shape's color is updated immediately to the new color.
   *
   * @param shape    the shape to which this transformation applies
   * @param newRed   the new red component (0.0 - 1.0)
   * @param newGreen the new green component (0.0 - 1.0)
   * @param newBlue  the new blue component (0.0 - 1.0)
   * @throws IllegalArgumentException if any of the color values are out of range (0.0 - 1.0)
   */
  public ChangeColorTransform(T shape, double newRed, double newGreen, double newBlue) {
    shape.setColor(newRed, newGreen, newBlue);
    this.newRed = newRed;
    this.newGreen = newGreen;
    this.newBlue = newBlue;

    this.description = "Change color to: (%.2f, %.2f, %.2f)".formatted(newRed, newGreen, newBlue);
  }

  /**
   * Applies this color change transformation to the specified shape.
   * The shape's color is updated to the new red, green, and blue values.
   *
   * @param shape the shape to transform, must implement {@code IShape}
   */
  @Override
  public void apply(T shape) {
    shape.setColor(newRed, newGreen, newBlue);
  }
}
