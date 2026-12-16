class Solution {
    public int rob(int[] nums) {
        int twoBack = 0;
        int oneBack = 0;
        for (int money : nums) {
            int best = Math.max(oneBack, twoBack + money);
            twoBack = oneBack;
            oneBack = best;
        }
        return oneBack;
    }
}
