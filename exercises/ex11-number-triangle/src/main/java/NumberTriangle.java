import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Exercise (Chapter: APIs, JSON, and Files) — reading data from a file into objects.
 *
 * A NumberTriangle is like a tree, but some nodes have two parents:
 *
 * <pre>
 *                  a
 *                b   c
 *              d   e   f
 *            h   i   j   k
 * </pre>
 *
 * base.left.right == base.right.left: the very same object (aliasing).
 */
public class NumberTriangle {

  private final int root;

  private NumberTriangle left;
  private NumberTriangle right;

  /**
   * Constructs a NumberTriangle with the given value at its root and no children.
   *
   * @param root the value at the root of this NumberTriangle
   */
  public NumberTriangle(int root) {
    this.root = root;
  }

  /**
   * Sets the left child of this NumberTriangle.
   *
   * @param left the NumberTriangle to use as the left child
   */
  public void setLeft(NumberTriangle left) {
    this.left = left;
  }

  /**
   * Sets the right child of this NumberTriangle.
   *
   * @param right the NumberTriangle to use as the right child
   */
  public void setRight(NumberTriangle right) {
    this.right = right;
  }

  /**
   * Returns the value stored at the root of this NumberTriangle.
   *
   * @return the root value
   */
  public int getRoot() {
    return root;
  }

  /**
   * Reports whether this NumberTriangle has no children.
   *
   * @return true if and only if both children are null
   */
  public boolean isLeaf() {
    return right == null && left == null;
  }

  /**
   * Follows path through this NumberTriangle structure ('l' = left; 'r' = right) and
   * returns the root value at the end of the path. An empty string returns the root
   * of this NumberTriangle.
   *
   * @param path the path to follow through this NumberTriangle
   * @return the root value at the location indicated by path
   */
  public int retrieve(String path) {
    NumberTriangle current = this;
    for (int i = 0; i < path.length(); i++) {
      if (path.charAt(i) == 'l') {
        current = current.left;
      } else {
        current = current.right;
      }
    }
    return current.root;
  }

  /**
   * Reads in the NumberTriangle structure from a file. Numbers on a line are
   * separated by spaces, and each row has one more number than the row above it.
   * The right child of one node is the left child of the next node over, so those
   * two refer to the SAME NumberTriangle object.
   *
   * @param fname the file to load the NumberTriangle structure from
   * @return the topmost NumberTriangle object in the structure read from the file
   * @throws IOException may naturally occur if an issue reading the file occurs
   */
  public static NumberTriangle loadTriangle(String fname) throws IOException {
    BufferedReader br = Files.newBufferedReader(Path.of(fname));

    NumberTriangle[] previousRow = null;   // the row built on the last iteration
    NumberTriangle top = null;

    String line = br.readLine();
    while (line != null) {
      if (!line.isBlank()) {
        // Build one NumberTriangle per number on this line.
        String[] parts = line.trim().split("\\s+");
        NumberTriangle[] currentRow = new NumberTriangle[parts.length];
        for (int i = 0; i < parts.length; i++) {
          currentRow[i] = new NumberTriangle(Integer.parseInt(parts[i]));
        }

        if (previousRow == null) {
          top = currentRow[0];             // the first line is the root
        } else {
          // Wire the previous row's nodes to this row's nodes. Neighbouring
          // parents share the child between them: that is the aliasing.
          for (int i = 0; i < previousRow.length; i++) {
            previousRow[i].setLeft(currentRow[i]);
            previousRow[i].setRight(currentRow[i + 1]);
          }
        }
        previousRow = currentRow;
      }
      line = br.readLine();
    }
    br.close();
    return top;
  }

  /**
   * Loads the example triangle and prints its root value.
   *
   * @param args unused
   * @throws IOException if the file cannot be read
   */
  public static void main(String[] args) throws IOException {
    NumberTriangle mt = NumberTriangle.loadTriangle("input_tree.txt");
    System.out.println("Root of the triangle: " + mt.getRoot());
  }
}