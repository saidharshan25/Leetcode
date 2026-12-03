import java.util.List;
class SortingThreeGroup {
    public int minimumOperations(List<Integer> nums) {
        int dp[] = new int[4];
        for (int num : nums) {
            dp[num]++;
            dp[2] = Math.max(dp[1], dp[2]);
            dp[3] = Math.max(dp[2], dp[3]);
        }
        return nums.size() - dp[3];
    }
}
