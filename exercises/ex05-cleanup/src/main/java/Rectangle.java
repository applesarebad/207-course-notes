/** Represents a rectangle with a width and height. */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Constructs a rectangle with the given width and height.
   *
   * @param width the rectangle width
   * @param height the rectangle height
   */
  public Rectangle(double width, double height) {
    this.width = width;
    this.height = height;
  }

  /**
   * Returns the area of this rectangle.
   *
   * @return the area
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales both dimensions by the given factor.
   *
   * @param factor the amount to scale both dimensions
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Reports whether this rectangle is larger than the other rectangle.
   *
   * @param other the rectangle to compare against
   * @return true if this rectangle has a larger area
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
