package list;
/*
k个一组翻转链表
输入
5
1 2 3 4 5
2
输出
2 1 4 3 5
*/
import java.util.*;

class ListNode {
    int val;
    ListNode next;

    ListNode(int val) {
        this.val = val;
    }
}

public class hot100_25 {

    // k个一组反转
    public static ListNode reverseKGroup(ListNode head, int k) {

        // 虚拟头节点
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        // pre 指向每组反转前的位置
        ListNode pre = dummy;

        while (true) {

            // 找到这一组的结尾
            ListNode end = pre;

            for (int i = 0; i < k && end != null; i++) {
                end = end.next;
            }

            // 不足 k 个
            if (end == null) {
                break;
            }

            // 保存下一组开始位置
            ListNode nextGroup = end.next;

            // 当前组开始节点
            ListNode start = pre.next;

            // 断开
            end.next = null;

            // 反转当前组
            pre.next = reverse(start);

            // start 反转后变尾巴
            start.next = nextGroup;

            // 移动 pre
            pre = start;
        }

        return dummy.next;
    }

    // 反转链表
    public static ListNode reverse(ListNode head) {

        ListNode prev = null;
        ListNode cur = head;

        while (cur != null) {

            ListNode next = cur.next;

            cur.next = prev;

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

        int k = sc.nextInt();

        ListNode head = buildList(nums);

        head = reverseKGroup(head, k);

        printList(head);
    }
}