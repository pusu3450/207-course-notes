public class OddSum {

    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};
        System.out.println("Sum of values at odd indices: " + oddSum(numbers));
    }

    public static int oddSum(int[] arr) {
        int total = 0;
        for (int i = 1; i < arr.length; i += 2) {
            total += arr[i];
        }
        return total;
    }
}
