/** A rectangle with mutable dimensions. */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Sets the initial dimensions.
   *
   * @param width initial width
   * @param height initial height
   */
  public Rectangle(double width, double height) {
    this.width = width;
    this.height = height;
  }

  /**
   * Computes the area.
   *
   * @return width times height
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales both dimensions.
   *
   * @param factor scale factor
   */
  public void scale(double factor) {
    width *= factor;
    height *= factor;
  }

  /**
   * Compares areas.
   *
   * @param other second rectangle
   * @return true if this rectangle has greater area
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
