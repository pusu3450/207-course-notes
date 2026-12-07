public class Robot {

  private static int count = 0;

  private final int id;

  private final String name;

  public Robot(String name) {
    this.name = name;
    this.id = count;
    count++;
  }

  public static int getCount() {
    return count;
  }

  public int getId() {
    return id;
  }

  public String getName() {
    return name;
  }
}
