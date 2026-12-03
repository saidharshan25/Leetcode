import java.util.Arrays;
class ShuffleArray {
    public static int[] shuffle(int[] nums, int n) {
        int[] result = new int[2 * n];
        int j = 0;
        for (int i = 0; i < n; i++) {
            result[j] = nums[i];
            result[j + 1] = nums[i + n];
            j = j + 2;
        }
        return result;
    }
    public static void main(String[] args) {
        int[] nums = {2, 5, 1, 3, 4, 7};
        int n = 3;
        int[] result = shuffle(nums, n);
        System.out.println(Arrays.toString(result));
    }
}
