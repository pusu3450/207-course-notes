import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class NumberTriangle {

  private final int root;

  private NumberTriangle left;
  private NumberTriangle right;

  public NumberTriangle(int root) {
    this.root = root;
  }

  public void setLeft(NumberTriangle left) {
    this.left = left;
  }

  public void setRight(NumberTriangle right) {
    this.right = right;
  }

  public int getRoot() {
    return root;
  }

  public boolean isLeaf() {
    return right == null && left == null;
  }

  public int retrieve(String path) {
    NumberTriangle node = this;
    for (int i = 0; i < path.length(); i++) {
      node = path.charAt(i) == 'l' ? node.left : node.right;
    }
    return node.root;
  }

  public static NumberTriangle loadTriangle(String fname) throws IOException {
    try (BufferedReader reader = Files.newBufferedReader(Path.of(fname))) {
      NumberTriangle top = new NumberTriangle(Integer.parseInt(reader.readLine().trim()));
      NumberTriangle[] parents = {top};
      String line;
      while ((line = reader.readLine()) != null) {
        String[] values = line.trim().split("\\s+");
        NumberTriangle[] children = new NumberTriangle[values.length];
        for (int i = 0; i < values.length; i++) {
          children[i] = new NumberTriangle(Integer.parseInt(values[i]));
        }
        for (int i = 0; i < parents.length; i++) {
          parents[i].setLeft(children[i]);
          parents[i].setRight(children[i + 1]);
        }
        parents = children;
      }
      return top;
    }
  }

  public static void main(String[] args) throws IOException {
    NumberTriangle mt = NumberTriangle.loadTriangle("input_tree.txt");
    System.out.println("Root of the triangle: " + mt.getRoot());
  }
}
