package album;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a snapshot of the current state of the photo album.
 * A snapshot captures the metadata (ID, timestamp, description) and the list of shapes
 * as they were at a specific moment in time.
 */
public class Snapshot extends AbstractSnapshot {

  /**
   * The list of shapes captured in this snapshot.
   */
  private final List<IShape> shapes;

  /**
   * Constructs a {@code Snapshot} with the specified description and list of shapes.
   * The list of shapes is copied to ensure immutability and prevent external modification.
   *
   * @param description a brief description of the snapshot
   * @param shapes      the list of shapes captured in the snapshot
   */
  public Snapshot(String description, List<IShape> shapes) {
    super(description);
    this.shapes = new ArrayList<>(shapes);
  }

  /**
   * Retrieves the list of shapes captured in this snapshot.
   * The returned list is unmodifiable to ensure the integrity of the snapshot.
   *
   * @return an unmodifiable list of shapes in their captured state
   */
  @Override
  public List<IShape> getShapes() {
    return Collections.unmodifiableList(shapes);
  }

  /**
   * Returns a string representation of the snapshot.
   * The representation includes the snapshot's metadata (ID, timestamp, and description)
   * followed by detailed information about each shape captured in the snapshot.
   *
   * @return a formatted string representation of the snapshot
   */
  @Override
  public String toString() {
    StringBuilder snapshotDetails = new StringBuilder(super.toString());
    snapshotDetails.append("\nShape Information:\n");
    for (IShape shape : shapes) {
      snapshotDetails.append(shape.getDescription()).append("\n");
    }
    return snapshotDetails.toString().trim();
  }

  /**
   * Retrieves a formatted metadata representation for the snapshot.
   *
   * @return a string with metadata details (ID, description, timestamp)
   */
  public String getSnapshotMetadata() {
    return String.format("Snapshot ID: %s\nDescription: %s\nTimestamp: %s",
        getID(), getDescription(), getTimeStamp());
  }

  /**
   * Generates an SVG representation of the snapshot.
   * Shapes are rendered in their current states.
   *
   * @return a string containing the SVG markup
   */
  public String toSVG() {
    StringBuilder svg = new StringBuilder("<svg width=\"1000\" height=\"1000\" xmlns=\"http://www.w3.org/2000/svg\">\n");
    for (IShape shape : getShapes()) {
      svg.append(shape.toSVG()).append("\n");
    }
    svg.append("</svg>");
    return svg.toString();
  }

  /**
   * Generates an HTML representation of the snapshot, including its metadata and SVG.
   *
   * @return a string containing the HTML markup
   */
  public String toHTML() {
    return """
        <div>
          <h2>Snapshot Metadata</h2>
          <p>ID: %s</p>
          <p>Description: %s</p>
          <p>Timestamp: %s</p>
          %s
        </div>
        """.formatted(getID(), getDescription(), getTimeStamp(), toSVG());
  }
}
