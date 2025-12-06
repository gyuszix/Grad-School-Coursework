package view;

import album.IShape;
import album.ISnapshot;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

/**
 * A web view that generates an HTML + SVG representation of snapshots
 * and writes it to an output file.
 */
public class WebView implements IView {

  private List<ISnapshot> snapshots;
  private final String outputFile;

  /**
   * Constructs a WebView with the specified output file.
   *
   * @param outputFile the name of the HTML file to generate
   */
  public WebView(String outputFile) {
    this.outputFile = outputFile;
  }

  @Override
  public void setSnapshots(List<ISnapshot> snapshots) {
    this.snapshots = snapshots;
  }

  @Override
  public void display() {
    if (snapshots == null || snapshots.isEmpty()) {
      throw new IllegalStateException("No snapshots available to display.");
    }

    // Generate HTML content
    StringBuilder html = new StringBuilder();
    html.append("<!DOCTYPE html>\n<html>\n<head>\n<title>Photo Album</title>\n</head>\n<body>\n");

    for (ISnapshot snapshot : snapshots) {
      html.append("<div>\n");
      html.append("<h2>Snapshot ID: ").append(snapshot.getID()).append("</h2>\n");
      html.append("<p>Description: ").append(snapshot.getDescription()).append("</p>\n");
      html.append("<svg width=\"1000\" height=\"1000\" xmlns=\"http://www.w3.org/2000/svg\">\n");

      for (IShape shape : snapshot.getShapes()) {
        html.append(shape.toSVG()).append("\n");
      }

      html.append("</svg>\n</div>\n");
    }

    html.append("</body>\n</html>");

    // Write HTML to the output file
    try (FileWriter writer = new FileWriter(outputFile)) {
      writer.write(html.toString());
    } catch (IOException e) {
      throw new IllegalStateException("Failed to write to output file.", e);
    }
  }
}
