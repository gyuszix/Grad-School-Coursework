package album;

/**
 * Represents an oval shape with specific dimensions, position, and color.
 * The {@code OvalShape} class defines the attributes and behavior of an oval
 * and implements the required methods from the {@code AbstractShape} class.
 */
public class OvalShape extends AbstractShape {

  /**
   * The horizontal radius (x-radius) of the oval.
   */
  private double xRadius;

  /**
   * The vertical radius (y-radius) of the oval.
   */
  private double yRadius;

  /**
   * Constructs an {@code OvalShape} with the specified name, position, dimensions, and color.
   *
   * @param name    the name of the oval
   * @param x       the x-coordinate of the oval's center
   * @param y       the y-coordinate of the oval's center
   * @param xRadius the horizontal radius of the oval, must be greater than 0
   * @param yRadius the vertical radius of the oval, must be greater than 0
   * @param red     the red component of the oval's color (0.0 - 1.0)
   * @param green   the green component of the oval's color (0.0 - 1.0)
   * @param blue    the blue component of the oval's color (0.0 - 1.0)
   * @throws IllegalArgumentException if the radius values are less than or equal to 0
   *                                  or if any color component is outside the range 0.0 to 1.0
   */
  public OvalShape(String name, double x, double y, double xRadius,
                   double yRadius, double red, double green, double blue) {
    super(name, x, y, red, green, blue);
    validateDimensions(xRadius, yRadius);
    this.xRadius = xRadius;
    this.yRadius = yRadius;
  }

  /**
   * Returns the type of the shape.
   *
   * @return the string "oval"
   */
  @Override
  public String getType() {
    return "oval";
  }

  /**
   * Retrieves the dimensions of the oval.
   * The dimensions are represented as an array where:
   * <ul>
   *     <li>Index 0: x-radius (horizontal radius)</li>
   *     <li>Index 1: y-radius (vertical radius)</li>
   * </ul>
   *
   * @return an array containing the x-radius and y-radius of the oval
   */
  @Override
  public double[] getDimensions() {
    return new double[]{xRadius, yRadius};
  }

  /**
   * Sets the dimensions of the oval.
   * The new dimensions must include exactly two values: x-radius and y-radius.
   *
   * @param dimensions an array containing the new x-radius and y-radius
   * @throws IllegalArgumentException if the number of dimensions is not 2
   *                                  or if the dimensions are invalid (e.g., less than or equal to 0)
   */
  @Override
  public void setDimensions(double... dimensions) {
    if (dimensions.length != 2) {
      throw new IllegalArgumentException("Oval must have 2 dimensions");
    }
    validateDimensions(dimensions);
    this.xRadius = dimensions[0];
    this.yRadius = dimensions[1];
  }

  /**
   * Retrieves the top-left corner (minimum corner) of the bounding box for the oval.
   * This is calculated based the center of the oval and its radii.
   *
   * @return an array containing the x and y coordinates of the minimum corner
   * This will be useful in the next assignment.
   */
  public double[] getMinCorner() {
    return new double[]{x - xRadius, y - yRadius};
  }

  /**
   * Retrieves a description of the oval.
   * The description includes the oval's type, name, center, dimensions, and color.
   *
   * @return a formatted string describing the oval
   */
  @Override
  public String getDescription() {
    return String.format(
        "Type: %s, Name: %s, Center: (%.1f, %.1f), X radius: %.1f, Y radius: %.1f, Color: (%.1f, %.1f, %.1f)",
        getType(), name, x, y, xRadius, yRadius, red, green, blue
    );
  }

  /**
   * Creates and returns a copy of this oval.
   * The copy will have the same name, position, dimensions, and color as the original oval.
   *
   * @return a new {@code OvalShape} instance that is a copy of this oval
   */
  @Override
  public IShape copy() {
    return new OvalShape(name, x, y, xRadius, yRadius, red, green, blue);
  }

  /**
   * Returns a string representation of the oval.
   * The string includes the oval's description.
   *
   * @return a string representation of the oval
   */
  @Override
  public String toString() {
    return getDescription();
  }
}