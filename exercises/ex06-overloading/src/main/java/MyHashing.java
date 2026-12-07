public class MyHashing {

  private int seed;

  public static final int MODULO = 42;

  public MyHashing() {
    this(0);
  }

  public MyHashing(int seed) {
    this.seed = seed;
  }

  public int hash(int value) {
    int previous = seed;
    seed = value;
    return previous;
  }

  public int hash(char value) {
    int previous = seed;
    seed = value;
    return (int) (((long) previous + value) % MODULO);
  }

  public static int hash(String value) {
    int sum = 0;
    for (char character : value.toCharArray()) {
      sum += character;
    }
    return sum;
  }
}
