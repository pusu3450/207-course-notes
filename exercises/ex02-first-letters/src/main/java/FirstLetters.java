public class FirstLetters {

    public static void main(String[] args) {
        String phrase = "Idol Long Oolong Vertical Europe University Toyota";
        System.out.println("First letters of \"" + phrase + "\": " + firstLetters(phrase));
    }

    public static String firstLetters(String words) {
        StringBuilder result = new StringBuilder();
        for (String word : words.split(" ")) {
            result.append(word.charAt(0));
        }
        return result.toString();
    }
}
