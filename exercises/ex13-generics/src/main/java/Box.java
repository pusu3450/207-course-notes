public class Box<T> {

  private T item;

  public void set(T item) {
    this.item = item;
  }

  public T get() {
    return item;
  }

  public boolean isEmpty() {
    return item == null;
  }

  public static <T extends Comparable<T>> T max(T a, T b) {
    return a.compareTo(b) >= 0 ? a : b;
  }
}
