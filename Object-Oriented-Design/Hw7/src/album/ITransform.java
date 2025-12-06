package album;

/**
 * Represents a transformation that can be applied to a shape.
 * This interface is designed to be generic, allowing transformations
 * to work with any type of shape that implements {@code IShape}.
 * By separating transformations from shapes, this design improves
 * scalability and maintains clear separation of concerns.
 *
 * @param <T> the type of shape this transformation can be applied to, must extend {@code IShape}
 */
public interface ITransform<T extends IShape> {

  /**
   * Applies this transformation to the specified shape.
   * The transformation modifies the shape in place, altering its properties
   * (e.g., position, dimensions, color) according to the specific transformation logic.
   * @param shape the shape to transform, must implement {@code IShape}
   * @throws IllegalArgumentException if the transformation cannot be applied
   */
  void apply(T shape);

  /**
   * Retrieves a description of this transformation.
   * The description provides a human-readable summary of what the transformation does.
   * @return the description of this transformation
   */
  String getDescription();
}
