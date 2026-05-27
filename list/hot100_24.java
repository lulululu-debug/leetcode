package list;
import java.util.*;
/*两两交换链表中的节点
4
1 2 3 4
输出2 1 4 3
*/
class ListNode{
    int val;
    ListNode next;

    public ListNode(int val) {
        this.val = val;
    }
    
}
public class hot100_24 {
    public static ListNode swapPairs(ListNode head){
         // 虚拟头节点
        ListNode dummy = new ListNode(0);

        dummy.next = head;

        ListNode cur = dummy;

        while (cur.next != null && cur.next.next != null) {

            // 待交换的两个节点
            ListNode first = cur.next;
            ListNode second = cur.next.next;

            // 保存后续节点
            ListNode nextPair = second.next;

            // 开始交换
            cur.next = second;

            second.next = first;

            first.next = nextPair;

            // 移动 cur
            cur = first;
        }

        return dummy.next;
    }
    // 构建链表
    public static ListNode buildList(int[] nums) {

        ListNode dummy = new ListNode(0);

        ListNode cur = dummy;

        for (int num : nums) {

            cur.next = new ListNode(num);

            cur = cur.next;
        }

        return dummy.next;
    }

    // 输出链表
    public static void printList(ListNode head) {

        while (head != null) {

            System.out.print(head.val);

            if (head.next != null) {
                System.out.print(" ");
            }

            head = head.next;
        }

        System.out.println();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] nums = new int[n];

        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        ListNode head = buildList(nums);

        head = swapPairs(head);

        printList(head);
    }
}
