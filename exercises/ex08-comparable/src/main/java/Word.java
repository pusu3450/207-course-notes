public class Word implements Comparable<Word> {

  private final String text;

  public Word(String text) {
    this.text = text;
  }

  public String getText() {
    return text;
  }

  @Override
  public int compareTo(Word other) {
    return Integer.compare(text.length(), other.text.length());
  }
}
