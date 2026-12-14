class ListNode {
    int val;
    ListNode next;
    ListNode(int val) { this.val = val; }
}
public class TestSolution {
    static void check(int... values) {
        ListNode[] nodes = new ListNode[values.length];
        ListNode head = null;
        for (int i = values.length - 1; i >= 0; i--) {
            nodes[i] = new ListNode(values[i]);
            nodes[i].next = head;
            head = nodes[i];
        }
        ListNode result = new Solution().reverseList(head);
        for (int i = values.length - 1; i >= 0; i--) {
            if (result != nodes[i] || result.val != values[i]) throw new AssertionError();
            result = result.next;
        }
        if (result != null) throw new AssertionError();
    }
    public static void main(String[] args) {
        check(1,2,3,4,5); check(1,2); check(); check(7); check(2,2,2); check(-1,0,1);
        java.util.Random random = new java.util.Random(206);
        for (int t = 0; t < 10000; t++) {
            int[] values = new int[random.nextInt(101)];
            for (int i = 0; i < values.length; i++) values[i] = random.nextInt(201)-100;
            check(values);
        }
        System.out.println("10006 tests passed");
    }
}
