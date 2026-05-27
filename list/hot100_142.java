package list;
import java.util.*;
/*环形链表Ⅱ
4
3 2 0 -4
1
输出
2
*/
class ListNode{
    int val;
    ListNode next;

    public ListNode(int val) {
        this.val = val;
    }
    
}
public class hot100_142 {
    public static ListNode detectCycle(ListNode head){
        ListNode slow = head;
        ListNode fast = head;
        while(fast!=null&&fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
            if(fast==slow){
                //找环入口
                ListNode p1 = head;
                ListNode p2 = slow;
                while(p1!=p2){
                    p1 = p1.next;
                    p2 = p2.next;
                }
                return p1;
            }
        }
        return null;
    }

    public static ListNode buildList(int[] nums,int pos){
        if(nums.length==0){
            return null;
        }
        ListNode[] nodes = new ListNode[nums.length];
        for (int i = 0; i < nums.length; i++) {
            nodes[i] = new ListNode(nums[i]);
        }
        for (int i = 0; i < nums.length-1; i++) {
            nodes[i].next = nodes[i+1];
        }
        if(pos!=-1){
            nodes[nums.length-1].next = nodes[pos];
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
        ListNode ans = detectCycle(head);
        if(ans == null){
            System.out.println("null");
        }else{
            System.out.println(ans.val);
        }
    }
}
