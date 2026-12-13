import java.util.Random;
public class TestSolution {
    static void check(int[] a, int k, int expected) {
        int actual = new Solution().subarraySum(a, k);
        if (actual != expected) throw new AssertionError(actual + " != " + expected);
    }
    static int brute(int[] a, int k) {
        int count = 0;
        for (int i = 0; i < a.length; i++) {
            int sum = 0;
            for (int j = i; j < a.length; j++) {
                sum += a[j];
                if (sum == k) count++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        check(new int[]{1,1,1},2,2);
        check(new int[]{1,2,3},3,2);
        check(new int[]{0,0,0},0,6);
        check(new int[]{1,-1,1},0,2);
        check(new int[]{5},5,1);
        check(new int[]{5},0,0);
        Random r = new Random(560);
        for (int t=0;t<10000;t++) {
            int[] a = new int[1+r.nextInt(20)];
            for (int i=0;i<a.length;i++) a[i]=r.nextInt(11)-5;
            int k=r.nextInt(21)-10;
            check(a,k,brute(a,k));
        }
        System.out.println("10006 tests passed");
    }
}
