/**
 * A rectangle.
 */
public class Rectangle {
  private double width;
  private double height;

    /**
     * Constructor.
     * @param w width
     * @param h height
     */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

    /**
     * Returns the area of this rectangle.
     * @return the area of this rectangle
     */
  public double area() {
    return width * height;
  }

  /**
   * scales the rectangle.
   *
   * @param factor factor to multiply by
   *
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

    /**
     * Returns if this is larger than other.
     *
     * @param other rectangle to compare with
     * @return if this is larger than other
     */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
