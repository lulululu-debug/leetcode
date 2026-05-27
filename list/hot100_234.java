package list;
import java.util.*;
/*回文链表
输入：
5
1 2 3 2 1
输出：true
*/
class ListNode{
    int val;
    ListNode next;
    public ListNode(int val) {
        this.val = val;
    }
}

public class hot100_234 {

     // 判断是否为回文链表
    public static boolean isPalindrome(ListNode head) {

        if (head == null || head.next == null) {
            return true;
        }

        // 1. 快慢指针找中点
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // 2. 反转后半部分
        ListNode secondHalf = reverse(slow);

        // 保存后半部分头节点
        ListNode p2 = secondHalf;

        ListNode p1 = head;

        // 3. 比较两部分
        while (p2 != null) {

            if (p1.val != p2.val) {
                return false;
            }

            p1 = p1.next;
            p2 = p2.next;
        }

        return true;
    }
    public static ListNode reverse(ListNode head){
        ListNode prev = null;
        ListNode cur = head;
        while(cur!=null){
            ListNode next = cur.next;
            cur.next = prev;
            prev = cur;
            cur = next;
        }
        return prev;
    }

    public static ListNode buildList(int[] nums){
        ListNode dummy = new ListNode(0);
        ListNode cur = dummy;
        for(int num :nums){
            cur.next = new ListNode(num);
            cur = cur.next;
        }
        return dummy.next;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        ListNode head = buildList(nums); 
        boolean res = isPalindrome(head);   
        System.out.println(res);
    }
}
