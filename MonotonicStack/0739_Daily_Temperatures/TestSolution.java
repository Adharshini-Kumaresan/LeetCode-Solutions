import java.util.Arrays;
import java.util.Random;

public class TestSolution {
    static void check(int[] input, int[] expected) {
        if (!Arrays.equals(new Solution().dailyTemperatures(input), expected))
            throw new AssertionError(Arrays.toString(input));
    }
    static int[] brute(int[] a) {
        int[] result = new int[a.length];
        for (int i = 0; i < a.length; i++)
            for (int j = i + 1; j < a.length; j++)
                if (a[j] > a[i]) { result[i] = j - i; break; }
        return result;
    }
    public static void main(String[] args) {
        check(new int[]{73,74,75,71,69,72,76,73}, new int[]{1,1,4,2,1,1,0,0});
        check(new int[]{30,40,50,60}, new int[]{1,1,1,0});
        check(new int[]{60,50,40}, new int[]{0,0,0});
        check(new int[]{70,70,71}, new int[]{2,1,0});
        check(new int[]{100}, new int[]{0});
        Random random = new Random(739);
        for (int t = 0; t < 10000; t++) {
            int[] a = new int[1 + random.nextInt(100)];
            for (int i = 0; i < a.length; i++) a[i] = 30 + random.nextInt(71);
            check(a, brute(a));
        }
        int[] a = new int[100000]; Arrays.fill(a, 30); a[a.length-1] = 100;
        int[] expected = new int[a.length];
        for (int i = 0; i < a.length; i++) expected[i] = a.length-1-i;
        check(a, expected);
        System.out.println("10006 tests passed");
    }
}
