package list;
import java.util.*;
/*环形链表Ⅰ
4
3 2 0 -4
1
输出
true
*/
class ListNode{
    int val;
    ListNode next;
    public ListNode(int val) {
        this.val = val;
    }
}

public class hot100_141 {

    public static boolean hasCycle(ListNode head){
        ListNode slow = head;
        ListNode fast = head;
        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
            if(slow==fast){
                return true;
            }
        }
        return false;
    }

    public static ListNode buildList(int[] nums, int pos){
        if (nums.length == 0) {
            return null;
        }

        ListNode[] nodes = new ListNode[nums.length];

        // 创建节点
        for (int i = 0; i < nums.length; i++) {
            nodes[i] = new ListNode(nums[i]);
        }

        // 连接链表
        for (int i = 0; i < nums.length - 1; i++) {
            nodes[i].next = nodes[i + 1];
        }

        // 构造环
        if (pos != -1) {
            nodes[nums.length - 1].next = nodes[pos];
        }
        return nodes[0];
    }
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] nums = new int[n];

        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        int pos = sc.nextInt();

        ListNode head = buildList(nums, pos);

        System.out.println(hasCycle(head));
    }
}
