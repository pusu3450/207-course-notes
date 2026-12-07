public class DigitSum {

    public static void main(String[] args) {
        System.out.println("digitSum(12345) = " + digitSum(12345));
    }

    public static int digitSum(int n) {
        int sum = 0;
        while (n != 0) {
            sum += Math.abs(n % 10);
            n /= 10;
        }
        return sum;
    }
}
