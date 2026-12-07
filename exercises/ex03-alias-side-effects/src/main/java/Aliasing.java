import java.util.Arrays;

public class Aliasing {

    public static void main(String[] args) {
        int[] data = {1, 2, 3};
        addInPlace(data, 10);
        System.out.println("data after addInPlace: " + Arrays.toString(data));

        int[] original = {1, 2, 3};
        int[] copy = addCopy(original, 10);
        System.out.println("original stays:        " + Arrays.toString(original));
        System.out.println("copy (new array):      " + Arrays.toString(copy));
    }

    public static void addInPlace(int[] arr, int amount) {
        for (int i = 0; i < arr.length; i++) {
            arr[i] += amount;
        }
    }

    public static int[] addCopy(int[] arr, int amount) {
        int[] copy = arr.clone();
        addInPlace(copy, amount);
        return copy;
    }
}
