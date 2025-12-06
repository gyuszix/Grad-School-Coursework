package view;

import album.IAlbumModel;
import album.PhotoAlbumModel;
import controller.PhotoAlbumController;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class PhotoAlbumMain {

  public static void main(String[] args) {
    if (args.length < 4) {
      System.err.println("Usage: java -cp . view.PhotoAlbumMain -in <input_file> -view <view_type> [-out <output_file>] [xmax ymax]");
      System.exit(1);
    }

    String inputFile = null;
    String viewType = null;
    String outputFile = null;
    int width = 1000; // Default width
    int height = 1000; // Default height

    // Parse command-line arguments
    for (int i = 0; i < args.length; i++) {
      switch (args[i]) {
        case "-in":
          inputFile = args[++i];
          break;
        case "-view":
        case "-v":
          viewType = args[++i];
          break;
        case "-out":
          outputFile = args[++i];
          break;
        default:
          if (args[i].matches("\\d+")) {
            if (width == 1000) {
              width = Integer.parseInt(args[i]);
            } else {
              height = Integer.parseInt(args[i]);
            }
          } else {
            System.err.printf("Unknown argument: %s%n", args[i]);
            System.exit(1);
          }
      }
    }

    // Validate mandatory arguments
    if (inputFile == null || viewType == null) {
      System.err.println("Input file (-in) and view type (-view) are mandatory.");
      System.exit(1);
    }

    System.out.println("Input file: " + inputFile);
    System.out.println("View type: " + viewType);
    System.out.println("Output file: " + outputFile);
    System.out.println("Canvas dimensions: " + width + "x" + height);

    try {
      // Read the input file
      List<String> commands = Files.readAllLines(Path.of(inputFile));
      System.out.println("Commands from input file:");
      commands.forEach(System.out::println);

      // Initialize the model
      IAlbumModel model = new PhotoAlbumModel();

      // Parse commands into the model
      try {
        CommandFileParser.parseCommands(model, commands);
      } catch (Exception e) {
        System.err.println("Error during command parsing: " + e.getMessage());
        e.printStackTrace();
        System.exit(1);
      }

      // Initialize the view
      IView view;
      if (viewType.equalsIgnoreCase("graphical")) {
        view = new GraphicalView(width, height);
      } else if (viewType.equalsIgnoreCase("web")) {
        if (outputFile == null) {
          System.err.println("Output file (-out) is required for web view.");
          System.exit(1);
        }
        view = new WebView(outputFile);
      } else {
        throw new IllegalArgumentException("Unknown view type: %s".formatted(viewType));
      }

      System.out.println("View initialized: " + view.getClass().getSimpleName());

      // Set up the controller
      PhotoAlbumController controller = new PhotoAlbumController(model, view);

      // Run the application
      System.out.println("Running the controller...");
      controller.run();

    } catch (IOException e) {
      System.err.printf("Error reading input file: %s%n", e.getMessage());
      System.exit(1);
    } catch (IllegalArgumentException e) {
      System.err.printf("Error: %s%n", e.getMessage());
      System.exit(1);
    }
  }
}
