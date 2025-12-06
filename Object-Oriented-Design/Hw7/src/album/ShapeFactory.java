package album;

/**
 * A factory class that creates shapes based on the specified type and parameters.
 * the {@code createShape} method creates a new shape object based on the type and parameters provided.
 * This ensures separation of concerns and allows for easy extension of new
 * shape types.
 * I used this factory for type encapsulation.
 */
public class ShapeFactory {

  /**
   *
   * @param type of shape to create, right now can be rectangle or oval
   * @param name name of the shape
   * @param params parameters for the shape, e.g., x, y, width, height, red, green, blue
   * @return the created shape as a {@code IShape} instance
   * @throws IllegalArgumentException if the type is not recognized or the parameters are invalid
   */
  public static IShape createShape(String type, String name, double... params) {
    return switch (type.toLowerCase()) {
      case "rectangle" -> {
        if (params.length != 7) {
          throw new IllegalArgumentException("Rectangle requires 7 " +
              "parameters: x, y, width, height, red, green, blue");
        }
        yield new RectangleShape(name, params[0], params[1], params[2], params[3], params[4], params[5], params[6]);
      }
      case "oval" -> {
        if (params.length != 7) {
          throw new IllegalArgumentException("Oval requires 7 " +
              "parameters: x, y, xRadius, yRadius, red, green, blue");
        }
        yield new OvalShape(name, params[0], params[1], params[2], params[3], params[4], params[5], params[6]);
      }
      default ->
          throw new IllegalArgumentException("Don't know that shape type");
    };
  }
}
