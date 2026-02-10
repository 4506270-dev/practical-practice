import java.util.Arrays;
import java.util.Random;

public class Sorting {

    public static void main(String[] args) {
        int[] nums = new int[60000];
        Random r = new Random();

        for (int i = 0; i < nums.length; i++) {
            nums[i] = r.nextInt(100000);
        }

        Arrays.sort(nums);

        // Print first 10 numbers
        System.out.println("First 20 numbers:");
        for (int i = 0; i < 20; i++) {
            System.out.print(nums[i] + " ");
        }

        System.out.println("\n");

        // Print last 10 numbers
        System.out.println("Last 20 numbers:");
        for (int i = nums.length - 20; i < nums.length; i++) {
            System.out.print(nums[i] + " ");
        }
    }
}
