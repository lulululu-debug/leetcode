package list;
import java.util.*;
/*随机链表的复制
输入输出一致
5
7 -1
13 0
11 4
10 2
1 0
*/
class Node{
    int val;
    Node next;
    Node random;

    Node(int val) {
        this.val = val;
    }
}

public class hot100_138 {
    /**
     * 复制随机链表
     * 时间复杂度：O(n)
     * 空间复杂度：O(n)
     */
    // 复制随机链表
    public static Node copyRandomList(Node head) {

        if (head == null) {
            return null;
        }

        // 原节点 -> 新节点
        HashMap<Node, Node> map = new HashMap<>();

        // 第一遍：复制所有节点
        Node cur = head;
        while (cur != null) {
            map.put(cur, new Node(cur.val));
            cur = cur.next;
        }

        // 第二遍：连接 next 和 random
        cur = head;
        while (cur != null) {

            // 当前新节点
            Node newNode = map.get(cur);

            // 连接 next
            newNode.next = map.get(cur.next);

            // 连接 random
            newNode.random = map.get(cur.random);

            cur = cur.next;
        }

        return map.get(head);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (n == 0) {
            return;
        }

        Node[] nodes = new Node[n];
        int[] randomIndex = new int[n];

        // 创建节点
        for (int i = 0; i < n; i++) {
            int val = sc.nextInt();
            int random = sc.nextInt();

            nodes[i] = new Node(val);
            randomIndex[i] = random;
        }

        // 连接 next
        for (int i = 0; i < n - 1; i++) {
            nodes[i].next = nodes[i + 1];
        }

        // 连接 random
        for (int i = 0; i < n; i++) {
            if (randomIndex[i] != -1) {
                nodes[i].random = nodes[randomIndex[i]];
            }
        }

        Node head = nodes[0];

        // 复制
        Node newHead = copyRandomList(head);

        // 输出复制后的链表
        HashMap<Node, Integer> indexMap = new HashMap<>();

        Node cur = newHead;
        int idx = 0;

        while (cur != null) {
            indexMap.put(cur, idx++);
            cur = cur.next;
        }

        cur = newHead;

        while (cur != null) {

            int randomIdx = -1;

            if (cur.random != null) {
                randomIdx = indexMap.get(cur.random);
            }

            System.out.println(cur.val + " " + randomIdx);

            cur = cur.next;
        }
    }
}
