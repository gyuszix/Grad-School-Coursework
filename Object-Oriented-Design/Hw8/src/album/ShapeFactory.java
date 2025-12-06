package album;

/**
 * A factory class that creates shapes based on the specified type and parameters.
 */
public class ShapeFactory {

  /**
   * Creates a shape based on the specified type and parameters.
   *
   * @param type   the type of shape to create (e.g., "rectangle" or "oval")
   * @param name   the name of the shape
   * @param params parameters for the shape, including position, dimensions, and color
   * @return the created shape
   * @throws IllegalArgumentException if the parameters are invalid
   */
  public static IShape createShape(String type, String name, double... params) {
    return switch (type.toLowerCase()) {
      case "rectangle" -> {
        if (params.length != 7) {
          throw new IllegalArgumentException("Rectangle requires 7 parameters: x, y, width, height, red, green, blue");
        }
        yield new RectangleShape(
            name,
            params[0], params[1], // x, y
            params[2], params[3], // width, height
            params[4] / 255.0, params[5] / 255.0, params[6] / 255.0 // Normalize RGB
        );
      }
      case "oval" -> {
        if (params.length != 7) {
          throw new IllegalArgumentException("Oval requires 7 parameters: x, y, xRadius, yRadius, red, green, blue");
        }
        yield new OvalShape(
            name,
            params[0], params[1], // x, y
            params[2], params[3], // xRadius, yRadius
            params[4] / 255.0, params[5] / 255.0, params[6] / 255.0 // Normalize RGB
        );
      }
      default ->
          throw new IllegalArgumentException("Unknown shape type: " + type);
    };
  }
}
