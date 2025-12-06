package album;

/**
 * Represents the common attributes and behaviors of a shape in the photo album.
 * This abstract class provides a base implementation for shapes, including
 * properties like name, position, dimensions, and color.
 * Subclasses must implement specific details such as type, dimensions, and description.
 */
public abstract class AbstractShape implements IShape {

  /**
   * The name of the shape.
   */
  protected String name;

  /**
   * The x and y -coordinate of the shape's position.
   */
  protected double x;
  protected double y;

  /**
   * The color component of the shape's color (0.0 - 1.0).
   */
  protected double red;
  protected double green;
  protected double blue;

  /**
   * Constructs an abstract shape with the specified name, position, and color.
   *
   * @param name  the name of the shape
   * @param x     the x-coordinate of the shape's position
   * @param y     the y-coordinate of the shape's position
   * @param red   the red component of the shape's color (0.0 - 1.0)
   * @param green the green component of the shape's color (0.0 - 1.0)
   * @param blue  the blue component of the shape's color (0.0 - 1.0)
   * @throws IllegalArgumentException if the color values are not between 0.0 and 1.0
   */
  public AbstractShape(String name, double x, double y, double red, double green, double blue) {
    this.name = name;
    this.x = x;
    this.y = y;
    this.red = red;
    setColor(red, green, blue);
  }

  /**
   * Retrieves the name of the shape.
   *
   * @return the name of the shape
   */
  @Override
  public String getName() {
    return this.name;
  }

  /**
   * Retrieves the type of the shape.
   * Subclasses must define the type of the shape (e.g., rectangle, oval).
   *
   * @return the type of the shape
   */
  @Override
  public abstract String getType();

  /**
   * Retrieves the position of the shape.
   *
   * @return an array containing the x and y coordinates of the shape's position
   */
  @Override
  public double[] getPosition() {
    return new double[]{x, y};
  }

  /**
   * Retrieves the dimensions of the shape.
   * Subclasses must define the specific dimensions for their shape type.
   *
   * @return an array containing the dimensions of the shape
   */
  @Override
  public abstract double[] getDimensions();

  /**
   * Retrieves the color of the shape as an RGB array.
   *
   * @return an array containing the red, green, and blue components of the shape's color
   */
  @Override
  public double[] getColor() {
    return new double[]{red, green, blue};
  }

  /**
   * Retrieves a description of the shape.
   * Subclasses must provide a specific description for their shape type.
   *
   * @return the description of the shape
   */
  @Override
  public abstract String getDescription();

  /**
   * Sets the position of the shape.
   *
   * @param x the new x-coordinate of the shape's position
   * @param y the new y-coordinate of the shape's position
   */
  @Override
  public void setPosition(double x, double y) {
    this.x = x;
    this.y = y;
  }

  /**
   * Validates that the provided dimensions are greater than 0.
   * This method is intended for use in subclasses.
   *
   * @param dimensions the dimensions to validate
   * @throws IllegalArgumentException if any dimension is less than or equal to 0
   */
  protected void validateDimensions(double... dimensions) {
    for (double dimension : dimensions) {
      if (dimension <= 0) {
        throw new IllegalArgumentException("Dimensions must be greater than 0");
      }
    }
  }

  /**
   * Sets the dimensions of the shape.
   * Subclasses must override this method to handle specific dimensions.
   *
   * @param dimensions the new dimensions of the shape
   * @throws IllegalArgumentException if the dimensions are invalid
   */
  @Override
  public void setDimensions(double... dimensions) {
    validateDimensions(dimensions);
  }

  /**
   * Sets the color of the shape.
   *
   * @param red   the red component of the color (0.0 - 1.0)
   * @param green the green component of the color (0.0 - 1.0)
   * @param blue  the blue component of the color (0.0 - 1.0)
   * @throws IllegalArgumentException if any color value is outside the range 0.0 to 1.0
   */
  @Override
  public void setColor(double red, double green, double blue) {
    if (red < 0.0 || red > 1.0 || green < 0.0 || green > 1.0 || blue < 0.0 || blue > 1.0) {
      throw new IllegalArgumentException("Color values must be between 0 and 1");
    }
    this.red = red;
    this.green = green;
    this.blue = blue;
  }

  /**
   * Creates and returns a deep copy of the shape.
   * Subclasses must override this method to provide specific copying logic.
   *
   * @return a copy of the shape
   */
  @Override
  public abstract IShape copy();

  @Override
  public abstract String toSVG();
}
