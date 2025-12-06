package album;

/**
 * Represents a rectangle shape with specific dimensions, position, and color.
 */
public class RectangleShape extends AbstractShape {

  private double width;
  private double height;

  /**
   * Constructs a rectangle shape with the specified attributes.
   *
   * @param name   the name of the rectangle
   * @param x      the x-coordinate of the rectangle's position
   * @param y      the y-coordinate of the rectangle's position
   * @param width  the width of the rectangle
   * @param height the height of the rectangle
   * @param red    the red component of the color (0.0 - 1.0)
   * @param green  the green component of the color (0.0 - 1.0)
   * @param blue   the blue component of the color (0.0 - 1.0)
   */
  public RectangleShape(String name, double x, double y, double width, double height,
                        double red, double green, double blue) {
    super(name, x, y, red, green, blue);
    if (width <= 0 || height <= 0) {
      throw new IllegalArgumentException("Width and height must be positive.");
    }
    this.width = width;
    this.height = height;
  }

  @Override
  public String getType() {
    return "rectangle";
  }

  @Override
  public double[] getDimensions() {
    return new double[]{width, height};
  }

  @Override
  public void setDimensions(double... dimensions) {
    if (dimensions.length != 2) {
      throw new IllegalArgumentException("Rectangle requires exactly 2 dimensions.");
    }
    this.width = dimensions[0];
    this.height = dimensions[1];
  }

  @Override
  public String toSVG() {
    return String.format(
        "<rect x=\"%.1f\" y=\"%.1f\" width=\"%.1f\" height=\"%.1f\" fill=\"rgb(%d,%d,%d)\" />",
        x, y, width, height,
        (int) (red * 255), (int) (green * 255), (int) (blue * 255)
    );
  }

  /**
   * Returns a string description of the rectangle.
   *
   * @return a string describing the rectangle
   */
  @Override
  public String getDescription() {
    return String.format(
        "Type: %s, Name: %s, Position: (%.1f, %.1f), Width: %.1f, Height: %.1f, Color: (%.1f, %.1f, %.1f)",
        getType(), name, x, y, width, height, red, green, blue
    );
  }

  /**
   * Creates a deep copy of the rectangle.
   *
   * @return a new {@code RectangleShape} with the same attributes
   */
  @Override
  public IShape copy() {
    return new RectangleShape(name, x, y, width, height, red, green, blue);
  }
}
