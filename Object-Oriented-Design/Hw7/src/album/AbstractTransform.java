package album;

/**
 * Represents the base functionality for all transformations that can be applied to shapes.
 * This abstract class provides a common structure for transformations, including a description
 * of the transformation and an abstract method to apply it to a shape.
 *
 * @param <T> the type of shape this transformation can be applied to, must extend {@code IShape}
 */
public abstract class AbstractTransform<T extends IShape> implements ITransform<T> {

  /**
   * A human-readable description of the transformation.
   */
  protected String description;

  /**
   * Retrieves the description of the transformation.
   * The description provides details about what the transformation does (e.g., "Move to (x, y)").
   *
   * @return the description of the transformation
   */
  @Override
  public String getDescription() {
    return this.description;
  }

  /**
   * Applies the transformation to the specified shape.
   * Subclasses must provide the implementation for how the transformation modifies the shape.
   *
   * @param shape the shape to transform, must implement {@code IShape}
   * @throws IllegalArgumentException if the transformation cannot be applied to the shape
   */
  public abstract void apply(T shape);
}
