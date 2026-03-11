import java.util.Arrays;
public class Arrays3{
    public static void main(String[] args) {
        int[] original = {1, 2, 3, 2, 4, 1, 5};
        int n = original.length;

       int[] temp = new int[n];
        int newLength = 0;

        for (int i = 0; i < n; i++) {
            boolean duplicate = false;
            for (int j = 0; j < newLength; j++) {
                if (original[i] == temp[j]) {
                    duplicate = true;
                    break;
                }
            }
            if (!duplicate) {
                temp[newLength++] = original[i];
            }
        }

        int[] unique = Arrays.copyOf(temp, newLength);

        System.out.println("Original: " + Arrays.toString(original));
        System.out.println("Without duplicates: " + Arrays.toString(unique));
    }
}