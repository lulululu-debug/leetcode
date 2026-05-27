package list;
import java.util.*;
/*相交链表
输入：intersectVal = 2, listA = [1,9,1,2,4], listB = [3,2,4], skipA = 3, skipB = 1
2
5
1 9 1 2 4
3
3 2 4
3
1
输出：
2
*/
class ListNode{
    int val;
    ListNode next;

    ListNode(int val) {
        this.val=val;
    }
}

public class hot100_160 {
    public static ListNode getIntersectionNode(ListNode headA, ListNode headB){
        if(headA==null || headB == null){
            return null;
        }
        ListNode pA = headA;
        ListNode pB = headB;

        while(pA!=pB){
            //使AB两条都走过a+b+c
            pA = (pA==null)?headB:pA.next;
            pB = (pB==null)?headA:pB.next;
        }
        return pA;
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

    public static ListNode getNode(ListNode head, int skip){
        while(skip>0){
            head = head.next;
            skip--;
        }
        return head;
    }

    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    // 1. 先读取 intersectVal，用它来判断是否真的有交点
    int intersectVal = sc.nextInt(); 
    
    // A长度与数值
    int nA = sc.nextInt();
    int[] arrA = new int[nA];
    for (int i = 0; i < nA; i++) arrA[i] = sc.nextInt();

    // B长度与数值
    int nB = sc.nextInt();
    int[] arrB = new int[nB];
    for (int i = 0; i < nB; i++) arrB[i] = sc.nextInt();

    // skipA skipB
    int skipA = sc.nextInt();
    int skipB = sc.nextInt();

    ListNode headA = buildList(arrA);
    ListNode headB = buildList(arrB);

    // 2. 修改判断条件：只有当 intersectVal 不为 0 时才进行拼接
    if (intersectVal != 0) {
        ListNode intersect = getNode(headA, skipA);

        // 找到 B 链表需要拼接位置的前一个节点
        ListNode p = headB;
        for (int i = 0; i < skipB - 1; i++) {
            p = p.next;
        }
        // 将 B 的后半段指向 A 的交点节点，形成 Y 字形
        p.next = intersect;
    }

    ListNode ans = getIntersectionNode(headA, headB);

    if (ans == null) {
        System.out.println("null"); 
    } else {
        System.out.println(ans.val);
    }
}
}
