package album;

/**
 * Represents a generic shape in the photo album.
 * The {@code IShape} interface defines the common behavior for all shapes,
 * including getting and setting properties like position, dimensions, and color.
 * This interface serves as the foundation for all shape types in the album
 * and supports operations such as copying and retrieving a description of the shape.
 */
public interface IShape {

  /**
   * Retrieves the name of the shape.
   *
   * @return the name of the shape
   */
  String getName();

  /**
   * Retrieves the type of the shape (e.g., rectangle, oval).
   *
   * @return the type of the shape
   */
  String getType();

  /**
   * Retrieves the position of the shape.
   * For shapes like rectangles, this typically refers to the top-left corner.
   *
   * @return an array representing the position of the shape as [x, y]
   */
  double[] getPosition();

  /**
   * Retrieves the dimensions of the shape.
   * For rectangles, this could represent [width, height],
   * while for ovals, it might represent [x-radius, y-radius].
   *
   * @return an array representing the dimensions of the shape
   */
  double[] getDimensions();

  /**
   * Retrieves the color of the shape in RGB format.
   * The values range between 0.0 and 1.0 for red, green, and blue components.
   *
   * @return an array representing the RGB color of the shape as [red, green, blue]
   */
  double[] getColor();

  /**
   * Retrieves a description of the shape.
   * The description provides a human-readable summary of the shape's properties.
   *
   * @return the description of the shape
   */
  String getDescription();

  /**
   * Sets the position of the shape.
   *
   * @param x the x-coordinate of the shape's new position
   * @param y the y-coordinate of the shape's new position
   */
  void setPosition(double x, double y);

  /**
   * Sets the dimensions of the shape.
   * The specific interpretation of the dimensions depends on the shape type.
   *
   * @param dimensions an array representing the new dimensions of the shape
   * @throws IllegalArgumentException if dimensions are invalid (e.g., negative or zero values)
   */
  void setDimensions(double... dimensions);

  /**
   * Sets the color of the shape.
   * The red, green, and blue components must be between 0.0 and 1.0.
   *
   * @param red the red component of the color
   * @param green the green component of the color
   * @param blue the blue component of the color
   * @throws IllegalArgumentException if any color component is outside the range 0.0 to 1.0
   */
  void setColor(double red, double green, double blue);

  /**
   * Creates and returns a deep copy of this shape.
   * The copy will have the same properties but will be independent of the original shape.
   *
   * @return a new {@code IShape} instance that is a copy of this shape
   */
  IShape copy();

  /**
   * Generates the SVG rep of the shape.
   * @return a string representing the shape in SVG format
   */
  String toSVG();
}
