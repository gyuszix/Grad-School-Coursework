package album;

/**
 * Represents an oval shape with specific dimensions, position, and color.
 */
public class OvalShape extends AbstractShape {

  private double xRadius;
  private double yRadius;

  /**
   * Constructs an oval shape with the specified attributes.
   *
   * @param name    the name of the oval
   * @param x       the x-coordinate of the oval's center
   * @param y       the y-coordinate of the oval's center
   * @param xRadius the horizontal radius of the oval
   * @param yRadius the vertical radius of the oval
   * @param red     the red component of the color (0.0 - 1.0)
   * @param green   the green component of the color (0.0 - 1.0)
   * @param blue    the blue component of the color (0.0 - 1.0)
   */
  public OvalShape(String name, double x, double y, double xRadius, double yRadius,
                   double red, double green, double blue) {
    super(name, x, y, red, green, blue);
    if (xRadius <= 0 || yRadius <= 0) {
      throw new IllegalArgumentException("Radii must be positive.");
    }
    this.xRadius = xRadius;
    this.yRadius = yRadius;
  }

  @Override
  public String getType() {
    return "oval";
  }

  @Override
  public double[] getDimensions() {
    return new double[]{xRadius, yRadius};
  }

  @Override
  public void setDimensions(double... dimensions) {
    if (dimensions.length != 2) {
      throw new IllegalArgumentException("Oval requires exactly 2 dimensions.");
    }
    this.xRadius = dimensions[0];
    this.yRadius = dimensions[1];
  }

  @Override
  public String toSVG() {
    return String.format(
        "<ellipse cx=\"%.1f\" cy=\"%.1f\" rx=\"%.1f\" ry=\"%.1f\" fill=\"rgb(%d,%d,%d)\" />",
        x, y, xRadius, yRadius,
        (int) (red * 255), (int) (green * 255), (int) (blue * 255)
    );
  }

  /**
   * Returns a string description of the oval.
   *
   * @return a string describing the oval
   */
  @Override
  public String getDescription() {
    return String.format(
        "Type: %s, Name: %s, Center: (%.1f, %.1f), X radius: %.1f, Y radius: %.1f, Color: (%.1f, %.1f, %.1f)",
        getType(), name, x, y, xRadius, yRadius, red, green, blue
    );
  }

  /**
   * Creates a deep copy of the oval.
   *
   * @return a new {@code OvalShape} with the same attributes
   */
  @Override
  public IShape copy() {
    return new OvalShape(name, x, y, xRadius, yRadius, red, green, blue);
  }
}