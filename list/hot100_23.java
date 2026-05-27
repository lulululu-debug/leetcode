package list;
import java.util.*;
/*合并k个升序链表
3
3
1 4 5
3
1 3 4
2
2 6
输出：1 1 2 3 4 4 5 6
*/
class ListNode{
    int val;
    ListNode next;

    public ListNode(int val) {
        this.val = val;
    }
    
}
public class hot100_23 {
      // 合并K个升序链表
    public static ListNode mergeKLists(ListNode[] lists) {

        // 小根堆
        PriorityQueue<ListNode> pq =
                new PriorityQueue<>((a, b) -> a.val - b.val);

        // 所有链表头节点加入堆
        for (ListNode node : lists) {
            if (node != null) {
                pq.offer(node);
            }
        }

        ListNode dummy = new ListNode(0);
        ListNode cur = dummy;

        while (!pq.isEmpty()) {

            // 取最小节点
            ListNode node = pq.poll();

            cur.next = node;
            cur = cur.next;

            // 下一个节点入堆
            if (node.next != null) {
                pq.offer(node.next);
            }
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
        int k = sc.nextInt();
        ListNode[] lists = new ListNode[k];
        // 输入 k 个链表
        for(int i=0; i<k;i++){
            int n = sc.nextInt();

            ListNode dummy = new ListNode(0);
            ListNode cur = dummy;

            for (int j = 0; j < n; j++) {
                int val = sc.nextInt();
                cur.next = new ListNode(val);
                cur = cur.next;
            }
            lists[i] = dummy.next;
        }
        ListNode head = mergeKLists(lists);
        printList(head);
    }
}
