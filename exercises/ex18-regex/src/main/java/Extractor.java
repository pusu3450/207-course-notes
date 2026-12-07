import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Extractor {

  private static final Pattern COURSE_CODE = Pattern.compile("[A-Z]{3}(\\d{3})[A-Z]\\d[A-Z]");

  private static final Pattern EMAIL =
      Pattern.compile("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}");

  private static final String MASK = "***";

  public static List<String> findCourseCodes(String text) {
    List<String> results = new ArrayList<>();
    Matcher matcher = COURSE_CODE.matcher(text);
    while (matcher.find()) {
      results.add(matcher.group());
    }
    return results;
  }

  public static List<String> findCourseNumbers(String text) {
    List<String> results = new ArrayList<>();
    Matcher matcher = COURSE_CODE.matcher(text);
    while (matcher.find()) {
      results.add(matcher.group(1));
    }
    return results;
  }

  public static String maskEmails(String text) {
    return EMAIL.matcher(text).replaceAll(MASK);
  }
}
