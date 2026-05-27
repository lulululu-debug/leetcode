package list;
import java.util.*;
/*删除链表的倒数第n个结点
输入
5
1 2 3 4 5
2
输出 1 2 3 5
*/
class ListNode{
    int val;
    ListNode next;

    public ListNode(int val) {
        this.val = val;
    }
}

public class hot100_19 {
    public static ListNode deleteNode(ListNode head, int n) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode fast = dummy;
        ListNode slow = dummy;

        for (int i = 0; i < n; i++) {
            fast = fast.next;
        }

        while(fast.next!=null){
            fast = fast.next;
            slow = slow.next;
        }

        slow.next = slow.next.next;
        return dummy.next;
    }

    public static ListNode buildList(int[] nums){
        ListNode dummy = new ListNode(0);
        ListNode cur = dummy;
        for(int num:nums){
            cur.next = new ListNode(num);
            cur = cur.next;
        }
        return dummy.next;
    }
    public static void printList(ListNode head){
        while(head!=null){
            System.out.print(head.val);
            if(head.next!=null){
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
        head = deleteNode(head, k);
        printList(head);
    }    
}
