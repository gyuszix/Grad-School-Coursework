package album;

/**
 * Represents a transformation that resizes a shape to new dimensions.
 * This transformation modifies the dimensions of a shape while preserving
 * other attributes such as position and color.
 *
 * @param <T> the type of shape this transformation can be applied to, must extend {@code IShape}
 */
public class ResizeTransform<T extends IShape> extends AbstractTransform<T> {

  /**
   * The new dimensions to resize the shape to.
   */
  private final double[] newDimensions;

  /**
   * Constructs a resize transformation with the specified new dimensions.
   *
   * @param newDimensions the new dimensions for the shape, must be greater than 0
   * @throws IllegalArgumentException if no dimensions are provided or if any dimension is less than or equal to 0
   */
  public ResizeTransform(double... newDimensions) {
    if (newDimensions.length == 0) {
      throw new IllegalArgumentException("Cannot be zero dimensions");
    }
    for (double e : newDimensions) {
      if (e <= 0) {
        throw new IllegalArgumentException("Dimensions must be greater than 0");
      }
    }
    this.newDimensions = newDimensions.clone();
    this.description = buildDescription(newDimensions);
  }

  /**
   * Builds a human-readable description of the resize transformation.
   *
   * @param dimensions the dimensions to include in the description
   * @return a formatted string describing the resize transformation
   */
  private String buildDescription(double... dimensions) {
    StringBuilder sb = new StringBuilder("Resize to: ");
    for (int i = 0; i < dimensions.length; i++) {
      sb.append(String.format("Dim%d = %.1f ", i + 1, dimensions[i]));
    }
    return sb.toString().trim();
  }

  /**
   * Applies this resize transformation to the specified shape.
   * The shape's dimensions will be updated to the new dimensions specified
   * in this transformation.
   *
   * @param shape the shape to transform, must implement {@code IShape}
   * @throws IllegalArgumentException if the shape cannot accept the new dimensions
   */
  @Override
  public void apply(T shape) {
    shape.setDimensions(newDimensions);
  }
}
