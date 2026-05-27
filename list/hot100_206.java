package list;
import java.util.*;

class ListNode {
    int val;
    ListNode next;

    ListNode(int val) {
        this.val = val;
    }
}

public class hot100_206 {

    // 反转链表
    public static ListNode reverseList(ListNode head) {

        ListNode prev = null;
        ListNode cur = head;

        while (cur != null) {

            // 保存下一个节点
            ListNode next = cur.next;

            // 反转指针
            cur.next = prev;

            // 移动指针
            prev = cur;
            cur = next;
        }

        return prev;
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

        ListNode cur = head;

        while (cur != null) {

            System.out.print(cur.val);

            if (cur.next != null) {
                System.out.print(" ");
            }

            cur = cur.next;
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

        head = reverseList(head);

        printList(head);
    }
}