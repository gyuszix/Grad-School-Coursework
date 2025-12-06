package album;

/**
 * Represents a rectangle shape with specific dimensions, position, and color.
 * The {@code RectangleShape} class defines the attributes and behavior of a rectangle
 * and implements the required methods from the {@code AbstractShape} class.
 */
public class RectangleShape extends AbstractShape {

  /**
   * The width of the rectangle.
   */
  private double width;

  /**
   * The height of the rectangle.
   */
  private double height;

  /**
   * Constructs a {@code RectangleShape} with the specified name, position, dimensions, and color.
   *
   * @param name   the name of the rectangle
   * @param x      the x-coordinate of the rectangle's position
   * @param y      the y-coordinate of the rectangle's position
   * @param width  the width of the rectangle, must be greater than 0
   * @param height the height of the rectangle, must be greater than 0
   * @param red    the red component of the rectangle's color (0.0 - 1.0)
   * @param green  the green component of the rectangle's color (0.0 - 1.0)
   * @param blue   the blue component of the rectangle's color (0.0 - 1.0)
   * @throws IllegalArgumentException if the width or height is less than or equal to 0
   *                                  or if any color component is outside the range 0.0 to 1.0
   */
  public RectangleShape(String name, double x, double y, double width,
                        double height, double red, double green, double blue) {
    super(name, x, y, red, green, blue);
    if (width <= 0 || height <= 0) {
      throw new IllegalArgumentException("Height and width must be greater than 0");
    }
    this.width = width;
    this.height = height;
  }

  /**
   * Returns the type of the shape.
   *
   * @return the string "rectangle"
   */
  @Override
  public String getType() {
    return "rectangle";
  }

  /**
   * Retrieves the dimensions of the rectangle.
   * The dimensions are represented as an array where:
   * <ul>
   *     <li>Index 0: width</li>
   *     <li>Index 1: height</li>
   * </ul>
   *
   * @return an array containing the width and height of the rectangle
   */
  @Override
  public double[] getDimensions() {
    return new double[]{width, height};
  }

  /**
   * Retrieves a description of the rectangle.
   * The description includes the rectangle's type, name, position, dimensions, and color.
   *
   * @return a formatted string describing the rectangle
   */
  @Override
  public String getDescription() {
    return "Type: %s, Name: %s, Position: (%.1f, %.1f), Width: %.1f, Height: %.1f, Color: (%.1f, %.1f, %.1f)"
        .formatted(getType(), name, x, y, width, height, red, green, blue);
  }

  /**
   * Sets the dimensions of the rectangle.
   * The new dimensions must include exactly two values: width and height.
   *
   * @param dimensions an array containing the new width and height
   * @throws IllegalArgumentException if the number of dimensions is not 2
   *                                  or if the dimensions are invalid (e.g., less than or equal to 0)
   */
  @Override
  public void setDimensions(double... dimensions) {
    if (dimensions.length != 2) {
      throw new IllegalArgumentException("Rectangle must have 2 dimensions");
    }
    super.setDimensions(dimensions);
    this.width = dimensions[0];
    this.height = dimensions[1];
  }

  /**
   * Returns a string representation of the rectangle.
   * The string includes the rectangle's description.
   *
   * @return a string representation of the rectangle
   */
  @Override
  public String toString() {
    return getDescription();
  }

  /**
   * Creates and returns a copy of this rectangle.
   * The copy will have the same name, position, dimensions, and color as the original rectangle.
   *
   * @return a new {@code RectangleShape} instance that is a copy of this rectangle
   */
  @Override
  public IShape copy() {
    return new RectangleShape(name, x, y, width, height, red, green, blue);
  }
}
