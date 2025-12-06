package view;

import album.*;

import java.util.Arrays;
import java.util.List;

/**
 * Utility class for parsing and executing commands from a file on the photo album model.
 */
public class CommandFileParser {

  /**
   * Parses commands from the input file and applies them to the model.
   *
   * @param model    the photo album model
   * @param commands the list of command strings from the input file
   */
  public static void parseCommands(IAlbumModel model, List<String> commands) {
    for (String line : commands) {
      line = line.strip();
      if (line.isEmpty() || line.startsWith("#")) {
        continue; // Skip comments and empty lines
      }

      System.out.println("Processing line: " + line); // Debugging output
      String[] tokens = line.split("\\s+");
      System.out.println("Tokens: " + Arrays.toString(tokens)); // Debugging output

      try {
        switch (tokens[0].toLowerCase()) {
          case "shape" -> handleShapeCommand(model, tokens);
          case "move" -> handleMoveCommand(model, tokens);
          case "resize" -> handleResizeCommand(model, tokens);
          case "color" -> handleColorCommand(model, tokens);
          case "snapshot" -> handleSnapshotCommand(model, tokens);
          case "remove" -> handleRemoveCommand(model, tokens);
          default -> throw new IllegalArgumentException("Unknown command: " + tokens[0]);
        }
      } catch (Exception e) {
        System.err.println("Error processing line: " + line);
        System.err.println("Error: " + e.getMessage());
        throw e; // Re-throw to halt processing
      }
    }
  }

  private static void handleShapeCommand(IAlbumModel model, String[] tokens) {
    System.out.println("Processing shape command: " + String.join(" ", tokens)); // Debugging

    if (tokens.length != 10) { // Expecting exactly 10 tokens
      throw new IllegalArgumentException(
          "Invalid shape command. Expected 10 tokens: shape <name> <type> <x> <y> <dim1> <dim2> <red> <green> <blue>"
      );
    }

    String name = tokens[1];
    String type = tokens[2];
    double[] params = parseDoubles(tokens, 3, 10);
    System.out.println("Parsed parameters for shape: " + Arrays.toString(params)); // Debugging output
    model.addShape(ShapeFactory.createShape(type, name, params));
  }

  private static void handleMoveCommand(IAlbumModel model, String[] tokens) {
    if (tokens.length != 4) {
      throw new IllegalArgumentException(
          "Invalid move command. Expected 4 tokens: move <name> <newX> <newY>"
      );
    }

    String name = tokens[1];
    double x = Double.parseDouble(tokens[2]);
    double y = Double.parseDouble(tokens[3]);
    System.out.println("Moving shape " + name + " to (" + x + ", " + y + ")"); // Debugging output
    model.applyTransform(name, new MoveTransform(x, y));
  }

  private static void handleResizeCommand(IAlbumModel model, String[] tokens) {
    if (tokens.length != 4) {
      throw new IllegalArgumentException(
          "Invalid resize command. Expected 4 tokens: resize <name> <dim1> <dim2>"
      );
    }

    String name = tokens[1];
    double dim1 = Double.parseDouble(tokens[2]);
    double dim2 = Double.parseDouble(tokens[3]);
    System.out.println("Resizing shape " + name + " to dimensions: (" + dim1 + ", " + dim2 + ")"); // Debugging output
    model.applyTransform(name, new ResizeTransform(dim1, dim2));
  }

  private static void handleColorCommand(IAlbumModel model, String[] tokens) {
    if (tokens.length != 5) {
      throw new IllegalArgumentException(
          "Invalid color command. Expected 5 tokens: color <name> <red> <green> <blue>"
      );
    }

    String name = tokens[1];
    double red = Double.parseDouble(tokens[2]) / 255.0;
    double green = Double.parseDouble(tokens[3]) / 255.0;
    double blue = Double.parseDouble(tokens[4]) / 255.0;
    System.out.println("Changing color of shape " + name + " to RGB(" + red + ", " + green + ", " + blue + ")"); // Debugging output
    model.applyTransform(name, new ChangeColorTransform(red, green, blue));
  }

  private static void handleSnapshotCommand(IAlbumModel model, String[] tokens) {
    String description = tokens.length > 1 ? String.join(" ", tokens).substring(tokens[0].length() + 1) : "";
    System.out.println("Taking snapshot: " + description); // Debugging output
    model.takeSnapshot(description);
  }

  private static void handleRemoveCommand(IAlbumModel model, String[] tokens) {
    if (tokens.length != 2) {
      throw new IllegalArgumentException(
          "Invalid remove command. Expected 2 tokens: remove <name>"
      );
    }

    String name = tokens[1];
    System.out.println("Removing shape: " + name); // Debugging output
    model.removeShape(name);
  }

  private static double[] parseDoubles(String[] tokens, int start, int end) {
    double[] result = new double[end - start];
    for (int i = start; i < end; i++) {
      try {
        result[i - start] = Double.parseDouble(tokens[i]);
      } catch (NumberFormatException e) {
        throw new IllegalArgumentException("Invalid number format for parameter: " + tokens[i]);
      }
    }
    return result;
  }
}
