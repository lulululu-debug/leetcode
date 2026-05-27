package list;
import java.util.*;
/*两数相加
3
2 4 3
3
5 6 4
输出
7 0 8
*/
class ListNode{
    int val;
    ListNode next;

    public ListNode(int val) {
        this.val = val;
    }
}
public class hot100_2 {
     // 两数相加
    public static ListNode addTwoNumbers(ListNode l1, ListNode l2) {

        ListNode dummy = new ListNode(0);

        ListNode cur = dummy;

        int carry = 0;

        while (l1 != null || l2 != null || carry != 0) {

            int x = (l1 != null) ? l1.val : 0;

            int y = (l2 != null) ? l2.val : 0;

            int sum = x + y + carry;

            // 当前位
            cur.next = new ListNode(sum % 10);

            // 进位
            carry = sum / 10;

            cur = cur.next;

            if (l1 != null) {
                l1 = l1.next;
            }

            if (l2 != null) {
                l2 = l2.next;
            }
        }

        return dummy.next;
    }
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

        // 第一个链表长度
        int n1 = sc.nextInt();

        int[] arr1 = new int[n1];

        for (int i = 0; i < n1; i++) {
            arr1[i] = sc.nextInt();
        }

        // 第二个链表长度
        int n2 = sc.nextInt();

        int[] arr2 = new int[n2];

        for (int i = 0; i < n2; i++) {
            arr2[i] = sc.nextInt();
        }

        ListNode l1 = buildList(arr1);

        ListNode l2 = buildList(arr2);

        ListNode ans = addTwoNumbers(l1, l2);

        printList(ans);
    }
}
