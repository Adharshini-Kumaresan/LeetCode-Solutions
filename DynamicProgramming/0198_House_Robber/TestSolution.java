import java.util.Random;

public class TestSolution {
    static void check(int[] nums, int expected) {
        int actual = new Solution().rob(nums);
        if (actual != expected) throw new AssertionError(actual + " != " + expected);
    }
    static int brute(int[] nums, int i) {
        if (i >= nums.length) return 0;
        return Math.max(brute(nums, i + 1), nums[i] + brute(nums, i + 2));
    }
    public static void main(String[] args) {
        check(new int[]{1,2,3,1}, 4);
        check(new int[]{2,7,9,3,1}, 12);
        check(new int[]{0}, 0);
        check(new int[]{5}, 5);
        check(new int[]{2,1}, 2);
        check(new int[]{2,1,1,2}, 4);
        Random random = new Random(198);
        for (int t = 0; t < 10000; t++) {
            int[] nums = new int[1 + random.nextInt(12)];
            for (int i = 0; i < nums.length; i++) nums[i] = random.nextInt(401);
            check(nums, brute(nums, 0));
        }
        System.out.println("10006 tests passed");
    }
}
