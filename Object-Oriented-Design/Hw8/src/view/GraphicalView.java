package view;

import album.IShape;
import album.ISnapshot;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * A graphical view that displays snapshots in a Java Swing window.
 */
public class GraphicalView extends JFrame implements IView {

  private List<ISnapshot> snapshots;
  private int currentSnapshotIndex;

  private final JPanel canvas;
  private final JLabel metadataLabel;

  /**
   * Constructs a GraphicalView with the specified dimensions.
   *
   * @param width  the width of the window
   * @param height the height of the window
   */
  public GraphicalView(int width, int height) {
    super("Photo Album - Graphical View");
    this.setSize(width, height);
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    // Initialize layout
    this.setLayout(new BorderLayout());

    // Canvas for drawing shapes
    this.canvas = new JPanel() {
      @Override
      protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderSnapshot(g);
      }
    };
    this.canvas.setBackground(Color.WHITE);

    // Metadata label
    this.metadataLabel = new JLabel("", JLabel.CENTER);

    // Navigation buttons
    JPanel buttonPanel = new JPanel();
    JButton prevButton = new JButton("Previous");
    JButton nextButton = new JButton("Next");
    JButton jumpButton = new JButton("Jump");

    prevButton.addActionListener(e -> showPreviousSnapshot());
    nextButton.addActionListener(e -> showNextSnapshot());
    jumpButton.addActionListener(e -> jumpToSnapshot());

    buttonPanel.add(prevButton);
    buttonPanel.add(nextButton);
    buttonPanel.add(jumpButton);

    // Add components to the frame
    this.add(canvas, BorderLayout.CENTER);
    this.add(metadataLabel, BorderLayout.NORTH);
    this.add(buttonPanel, BorderLayout.SOUTH);
  }

  @Override
  public void setSnapshots(List<ISnapshot> snapshots) {
    this.snapshots = snapshots;
  }

  @Override
  public void display() {
    if (snapshots == null || snapshots.isEmpty()) {
      throw new IllegalStateException("No snapshots to display.");
    }
    currentSnapshotIndex = 0;
    updateView();
    this.setVisible(true);
  }

  /**
   * Updates the view to display the current snapshot.
   */
  private void updateView() {
    if (snapshots == null || snapshots.isEmpty()) {
      return;
    }
    ISnapshot snapshot = snapshots.get(currentSnapshotIndex);
    metadataLabel.setText("Snapshot ID: " + snapshot.getID() + " | " + snapshot.getDescription());
    canvas.repaint();
  }

  /**
   * Renders the current snapshot onto the canvas.
   *
   * @param g the graphics context for rendering
   */
  private void renderSnapshot(Graphics g) {
    if (snapshots == null || snapshots.isEmpty()) {
      return;
    }
    ISnapshot snapshot = snapshots.get(currentSnapshotIndex);
    for (IShape shape : snapshot.getShapes()) {
      renderShape(g, shape);
    }
  }

  /**
   * Renders an individual shape onto the canvas.
   *
   * @param g     the graphics context for rendering
   * @param shape the shape to render
   */
  private void renderShape(Graphics g, IShape shape) {
    g.setColor(new Color((float) shape.getColor()[0], (float) shape.getColor()[1], (float) shape.getColor()[2]));
    switch (shape.getType().toLowerCase()) {
      case "rectangle" -> {
        double[] pos = shape.getPosition();
        double[] dim = shape.getDimensions();
        g.fillRect((int) pos[0], (int) pos[1], (int) dim[0], (int) dim[1]);
      }
      case "oval" -> {
        double[] pos = shape.getPosition();
        double[] dim = shape.getDimensions();
        g.fillOval((int) (pos[0] - dim[0]), (int) (pos[1] - dim[1]), (int) (2 * dim[0]), (int) (2 * dim[1]));
      }
      default -> throw new IllegalArgumentException("Unsupported shape type: " + shape.getType());
    }
  }

  /**
   * Navigates to the previous snapshot, if available.
   */
  private void showPreviousSnapshot() {
    if (currentSnapshotIndex > 0) {
      currentSnapshotIndex--;
      updateView();
    } else {
      JOptionPane.showMessageDialog(this, "No previous snapshot.");
    }
  }

  /**
   * Navigates to the next snapshot, if available.
   */
  private void showNextSnapshot() {
    if (currentSnapshotIndex < snapshots.size() - 1) {
      currentSnapshotIndex++;
      updateView();
    } else {
      JOptionPane.showMessageDialog(this, "No next snapshot.");
    }
  }

  /**
   * Jumps to a specific snapshot based on user input.
   */
  private void jumpToSnapshot() {
    String input = JOptionPane.showInputDialog(this, "Enter snapshot index (0 to " + (snapshots.size() - 1) + "):");
    try {
      int index = Integer.parseInt(input);
      if (index >= 0 && index < snapshots.size()) {
        currentSnapshotIndex = index;
        updateView();
      } else {
        JOptionPane.showMessageDialog(this, "Invalid snapshot index.");
      }
    } catch (NumberFormatException e) {
      JOptionPane.showMessageDialog(this, "Invalid input. Please enter a number.");
    }
  }
}
